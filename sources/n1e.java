// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public abstract class n1e {
    public static final int[] a = {4, 6, 6, 8, 8, 8, 8, 8, 8, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12};

    public static void a(mm0 mm0Var, int i, int i2) {
        for (int i3 = 0; i3 < i2; i3 += 2) {
            int i4 = i - i3;
            int i5 = i4;
            while (true) {
                int i6 = i + i3;
                if (i5 <= i6) {
                    mm0Var.c(i5, i4);
                    mm0Var.c(i5, i6);
                    mm0Var.c(i4, i5);
                    mm0Var.c(i6, i5);
                    i5++;
                }
            }
        }
        int i7 = i - i2;
        mm0Var.c(i7, i7);
        int i8 = i7 + 1;
        mm0Var.c(i8, i7);
        mm0Var.c(i7, i8);
        int i9 = i + i2;
        mm0Var.c(i9, i7);
        mm0Var.c(i9, i8);
        mm0Var.c(i9, i9 - 1);
    }

    public static lm0 b(lm0 lm0Var, int i, int i2) {
        j45 j45Var;
        int i3 = lm0Var.b / i2;
        if (i2 == 4) {
            j45Var = j45.k;
        } else if (i2 == 6) {
            j45Var = j45.j;
        } else if (i2 == 8) {
            j45Var = j45.m;
        } else if (i2 == 10) {
            j45Var = j45.i;
        } else {
            if (i2 != 12) {
                wo6.j(dg9.m(i2, "Unsupported word size "));
                return null;
            }
            j45Var = j45.h;
        }
        ct4 ct4Var = new ct4(j45Var);
        int i4 = i / i2;
        int[] iArr = new int[i4];
        int i5 = lm0Var.b / i2;
        for (int i6 = 0; i6 < i5; i6++) {
            int i7 = 0;
            for (int i8 = 0; i8 < i2; i8++) {
                i7 |= lm0Var.d((i6 * i2) + i8) ? 1 << ((i2 - i8) - 1) : 0;
            }
            iArr[i6] = i7;
        }
        ct4Var.Y(iArr, i4 - i3);
        lm0 lm0Var2 = new lm0();
        lm0Var2.b(0, i % i2);
        for (int i9 = 0; i9 < i4; i9++) {
            lm0Var2.b(iArr[i9], i2);
        }
        return lm0Var2;
    }

    public static lm0 c(lm0 lm0Var, int i) {
        lm0 lm0Var2 = new lm0();
        int i2 = lm0Var.b;
        int i3 = (1 << i) - 2;
        int i4 = 0;
        while (i4 < i2) {
            int i5 = 0;
            for (int i6 = 0; i6 < i; i6++) {
                int i7 = i4 + i6;
                if (i7 >= i2 || lm0Var.d(i7)) {
                    i5 |= 1 << ((i - 1) - i6);
                }
            }
            int i8 = i5 & i3;
            if (i8 == i3) {
                lm0Var2.b(i8, i);
            } else if (i8 == 0) {
                lm0Var2.b(i5 | 1, i);
            } else {
                lm0Var2.b(i5, i);
                i4 += i;
            }
            i4--;
            i4 += i;
        }
        return lm0Var2;
    }
}
