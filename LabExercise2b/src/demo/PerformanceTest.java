package demo;

//2b. Performance test for StringBuffer and StringBuilder

public class PerformanceTest {
 public static void main(String[] args) {

     int iterations = 10000;

     // ===== StringBuffer =====
     long startBuffer = System.currentTimeMillis();

     StringBuffer sbuf = new StringBuffer();
     for (int i = 0; i < iterations; i++) {
         sbuf.append("AIET");
     }

     long endBuffer = System.currentTimeMillis();

     System.out.println("StringBuffer Time: " + (endBuffer - startBuffer) + " ms");


     // ===== StringBuilder =====
     long startBuilder = System.currentTimeMillis();

     StringBuilder sbuilder = new StringBuilder();
     for (int i = 0; i < iterations; i++) {
         sbuilder.append("AIET");
     }

     long endBuilder = System.currentTimeMillis();

     System.out.println("StringBuilder Time: " + (endBuilder - startBuilder) + " ms");


     // ===== Result =====
     if ((endBuffer - startBuffer) > (endBuilder - startBuilder)) {
         System.out.println("StringBuilder is faster than StringBuffer");
     } else {
         System.out.println("StringBuffer is faster than StringBuilder");
     }
 }
}