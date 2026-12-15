// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public abstract class qod {
    public static final int[] a = {4, 6, 6, 8, 8, 8, 8, 8, 8, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12};

    public static void a(bl0 bl0Var, int i, int i2) {
        for (int i3 = 0; i3 < i2; i3 += 2) {
            int i4 = i - i3;
            int i5 = i4;
            while (true) {
                int i6 = i + i3;
                if (i5 <= i6) {
                    bl0Var.c(i5, i4);
                    bl0Var.c(i5, i6);
                    bl0Var.c(i4, i5);
                    bl0Var.c(i6, i5);
                    i5++;
                }
            }
        }
        int i7 = i - i2;
        bl0Var.c(i7, i7);
        int i8 = i7 + 1;
        bl0Var.c(i8, i7);
        bl0Var.c(i7, i8);
        int i9 = i + i2;
        bl0Var.c(i9, i7);
        bl0Var.c(i9, i8);
        bl0Var.c(i9, i9 - 1);
    }

    public static al0 b(al0 al0Var, int i, int i2) {
        bz4 bz4Var;
        int i3 = al0Var.b / i2;
        if (i2 == 4) {
            bz4Var = bz4.k;
        } else if (i2 == 6) {
            bz4Var = bz4.j;
        } else if (i2 == 8) {
            bz4Var = bz4.m;
        } else if (i2 == 10) {
            bz4Var = bz4.i;
        } else {
            if (i2 != 12) {
                gi6.j(ps9.j(i2, "Unsupported word size "));
                return null;
            }
            bz4Var = bz4.h;
        }
        qq4 qq4Var = new qq4(bz4Var);
        int i4 = i / i2;
        int[] iArr = new int[i4];
        int i5 = al0Var.b / i2;
        for (int i6 = 0; i6 < i5; i6++) {
            int i7 = 0;
            for (int i8 = 0; i8 < i2; i8++) {
                i7 |= al0Var.d((i6 * i2) + i8) ? 1 << ((i2 - i8) - 1) : 0;
            }
            iArr[i6] = i7;
        }
        qq4Var.o(iArr, i4 - i3);
        al0 al0Var2 = new al0();
        al0Var2.b(0, i % i2);
        for (int i9 = 0; i9 < i4; i9++) {
            al0Var2.b(iArr[i9], i2);
        }
        return al0Var2;
    }

    public static al0 c(al0 al0Var, int i) {
        al0 al0Var2 = new al0();
        int i2 = al0Var.b;
        int i3 = (1 << i) - 2;
        int i4 = 0;
        while (i4 < i2) {
            int i5 = 0;
            for (int i6 = 0; i6 < i; i6++) {
                int i7 = i4 + i6;
                if (i7 >= i2 || al0Var.d(i7)) {
                    i5 |= 1 << ((i - 1) - i6);
                }
            }
            int i8 = i5 & i3;
            if (i8 == i3) {
                al0Var2.b(i8, i);
            } else if (i8 == 0) {
                al0Var2.b(i5 | 1, i);
            } else {
                al0Var2.b(i5, i);
                i4 += i;
            }
            i4--;
            i4 += i;
        }
        return al0Var2;
    }
}
