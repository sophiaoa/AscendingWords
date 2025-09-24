//4. Знайти слова, символи в яких йдуть в порядку зростання їх кодів. На вхід поступає рядок із словами. На виході – масив String.
package org.example;

public class Main {
    public static void main(String[] args) {
        // Вхідні дані
        String input = "abc abd ace dog aab";
        String[] words = input.split(" ");

        System.out.println("Вхідний рядок: " + input);

        // Масив для тимчасового зберігання
        String[] temp = new String[words.length];
        int count = 0;
        for (String word : words) {
            if (isAscending(word)) {
                temp[count] = word;
                count++;
            }
        }

        // Формуємо масив результату
        String[] result = new String[count];
        for (int i = 0; i < count; i++) {
            result[i] = temp[i];
        }

        // Виводимо масив
        System.out.print("Вихідний масив: [");
        for (int i = 0; i < result.length; i++) {
            System.out.print(result[i]);
            if (i < result.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println("]");

        // Перевірка кодів символів
        System.out.println("Перевірка:");
        for (String word : words) {
            System.out.print(word + ": ");
            for (int i = 0; i < word.length(); i++) {
                System.out.print((int)word.charAt(i) + " ");
            }
            System.out.println();
        }
    }

    // Метод для перевірки чи символи слова зростають
    public static boolean isAscending(String word) {
        for (int i = 0; i < word.length() - 1; i++) {
            if (word.charAt(i) >= word.charAt(i + 1)) {
                return false;
            }
        }
        return true;
    }
} 