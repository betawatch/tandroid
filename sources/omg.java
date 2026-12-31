// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public abstract class omg {
    public static final int[] a = {4, 6, 6, 8, 8, 8, 8, 8, 8, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12};

    public static void a(il0 il0Var, int i, int i2) {
        for (int i3 = 0; i3 < i2; i3 += 2) {
            int i4 = i - i3;
            int i5 = i4;
            while (true) {
                int i6 = i + i3;
                if (i5 <= i6) {
                    il0Var.d(i5, i4);
                    il0Var.d(i5, i6);
                    il0Var.d(i4, i5);
                    il0Var.d(i6, i5);
                    i5++;
                }
            }
        }
        int i7 = i - i2;
        il0Var.d(i7, i7);
        int i8 = i7 + 1;
        il0Var.d(i8, i7);
        il0Var.d(i7, i8);
        int i9 = i + i2;
        il0Var.d(i9, i7);
        il0Var.d(i9, i8);
        il0Var.d(i9, i9 - 1);
    }

    public static hl0 b(hl0 hl0Var, int i, int i2) {
        ox4 ox4Var;
        int i3 = hl0Var.b / i2;
        if (i2 == 4) {
            ox4Var = ox4.k;
        } else if (i2 == 6) {
            ox4Var = ox4.j;
        } else if (i2 == 8) {
            ox4Var = ox4.m;
        } else if (i2 == 10) {
            ox4Var = ox4.i;
        } else {
            if (i2 != 12) {
                qf6.j(loa.k(i2, "Unsupported word size "));
                return null;
            }
            ox4Var = ox4.h;
        }
        xc9 xc9Var = new xc9(ox4Var);
        int i4 = i / i2;
        int[] iArr = new int[i4];
        int i5 = hl0Var.b / i2;
        for (int i6 = 0; i6 < i5; i6++) {
            int i7 = 0;
            for (int i8 = 0; i8 < i2; i8++) {
                i7 |= hl0Var.d((i6 * i2) + i8) ? 1 << ((i2 - i8) - 1) : 0;
            }
            iArr[i6] = i7;
        }
        xc9Var.u(iArr, i4 - i3);
        hl0 hl0Var2 = new hl0();
        hl0Var2.b(0, i % i2);
        for (int i9 = 0; i9 < i4; i9++) {
            hl0Var2.b(iArr[i9], i2);
        }
        return hl0Var2;
    }

    public static hl0 c(hl0 hl0Var, int i) {
        hl0 hl0Var2 = new hl0();
        int i2 = hl0Var.b;
        int i3 = (1 << i) - 2;
        int i4 = 0;
        while (i4 < i2) {
            int i5 = 0;
            for (int i6 = 0; i6 < i; i6++) {
                int i7 = i4 + i6;
                if (i7 >= i2 || hl0Var.d(i7)) {
                    i5 |= 1 << ((i - 1) - i6);
                }
            }
            int i8 = i5 & i3;
            if (i8 == i3) {
                hl0Var2.b(i8, i);
            } else if (i8 == 0) {
                hl0Var2.b(i5 | 1, i);
            } else {
                hl0Var2.b(i5, i);
                i4 += i;
            }
            i4--;
            i4 += i;
        }
        return hl0Var2;
    }
}
