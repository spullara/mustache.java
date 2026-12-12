package com.github.mustachejava;

import org.junit.Test;

import java.io.StringReader;
import java.io.StringWriter;
import java.util.Locale;

import static org.junit.Assert.assertEquals;

public class Issue309Test {

    public static class Pizza {
        private final String ingredients;
        private final String sauces;

        public Pizza(String ingredients, String sauces) {
            this.ingredients = ingredients;
            this.sauces = sauces;
        }

        public String getIngredients() {
            return ingredients;
        }

        public String getSauces() {
            return sauces;
        }
    }

    @Test
    public void testPropertyStartingWithIInTurkishLocale() {
        Locale previous = Locale.getDefault();
        Locale.setDefault(Locale.forLanguageTag("tr-TR"));
        try {
            MustacheFactory factory = new DefaultMustacheFactory();
            Mustache mustache = factory.compile(
                    new StringReader("pizza: ingredients: {{ingredients}}; sauces: {{sauces}}."),
                    "template_name");
            StringWriter writer = new StringWriter();
            mustache.execute(writer, new Pizza("cheese, pepperoni", "tomato"));
            assertEquals("pizza: ingredients: cheese, pepperoni; sauces: tomato.", writer.toString());
        } finally {
            Locale.setDefault(previous);
        }
    }
}
