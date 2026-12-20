/*
 * File: App.java
 * Author: Szabó Balázs
 * Copyright: 2026, Szabó Balázs
 * Group: 2026/27 SZOFT II/E
 * Date: 2026-12-20
 * Github: https://github.com/szabobalazs930506-hub
 * Licenc: MIT
 */

import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Négyzet alapú gúla térfogatának számítása");

        System.out.print("Adja meg az alap egyik oldalát (a): ");
        double a = scanner.nextDouble();

        System.out.print("Adja meg a gúla magasságát (h): ");
        double h = scanner.nextDouble();

        double terfogat = (1.0 / 3.0) * Math.pow(a, 2) * h;

        System.out.printf("A gúla térfogata: %.2f\n", terfogat);

        scanner.close();
    }
}
