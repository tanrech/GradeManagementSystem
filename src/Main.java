import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        GradeManager manager = new GradeManager(5);

        try {
            manager.addGrade(85);
            manager.addGrade(90);
            manager.addGrade(70);
            manager.addGrade(110); // invalid input
        } catch (InvalidGradeException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            System.out.println("Add operation completed.");
        }

        manager.displayGrades();

        try {
            manager.sortGrades();
            manager.displayGrades();

            System.out.println("Average grade: " + manager.calculateAverage());
            System.out.println("Highest grade: " + manager.findHighest());
            System.out.println("Lowest grade: " + manager.findLowest());

            int result = manager.searchGrade(90);
            if (result != -1) {
                System.out.println("Grade found at index: " + result);
            } else {
                System.out.println("Grade not found.");
            }

        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }

        scanner.close();
    }
}