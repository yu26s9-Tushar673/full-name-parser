package com.pluralsight;

import java.util.Scanner;

public class FullNameParser
{

    public static void nameParser(Scanner scanner)
    {
        String input;
        String[] full;
        String first;
        String middle;
        String last;

        System.out.print("Enter your Name in this format (first last) or (first middle last): ");
        input = scanner.nextLine().trim();

        full = input.split(" ");

        if (full.length == 2)
        {
            first = full[0];
            middle = "(none)";
            last = full[1];
            System.out.println("First name: " + first
                    + "\nMiddle name: " + middle
                    + "\nLast name: " + last);
        }
        else if (full.length == 3)
        {
            first = full[0];
            middle = full[1];
            last = full[2];
            System.out.println("First name: " + first
                    + "\nMiddle name: " + middle
                    + "\nLast name: " + last);
        }

    }

    static void main()
    {
        Scanner scanner = new Scanner(System.in);
        nameParser(scanner);
    }
}
