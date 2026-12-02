// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public abstract class ijd {
    public static final int[] a = {4, 6, 6, 8, 8, 8, 8, 8, 8, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12};

    public static void a(ck0 ck0Var, int i, int i2) {
        for (int i3 = 0; i3 < i2; i3 += 2) {
            int i4 = i - i3;
            int i5 = i4;
            while (true) {
                int i6 = i + i3;
                if (i5 <= i6) {
                    ck0Var.c(i5, i4);
                    ck0Var.c(i5, i6);
                    ck0Var.c(i4, i5);
                    ck0Var.c(i6, i5);
                    i5++;
                }
            }
        }
        int i7 = i - i2;
        ck0Var.c(i7, i7);
        int i8 = i7 + 1;
        ck0Var.c(i8, i7);
        ck0Var.c(i7, i8);
        int i9 = i + i2;
        ck0Var.c(i9, i7);
        ck0Var.c(i9, i8);
        ck0Var.c(i9, i9 - 1);
    }

    public static bk0 b(bk0 bk0Var, int i, int i2) {
        zw4 zw4Var;
        int i3 = bk0Var.b / i2;
        if (i2 == 4) {
            zw4Var = zw4.k;
        } else if (i2 == 6) {
            zw4Var = zw4.j;
        } else if (i2 == 8) {
            zw4Var = zw4.m;
        } else if (i2 == 10) {
            zw4Var = zw4.i;
        } else {
            if (i2 != 12) {
                te6.i(nm9.j(i2, "Unsupported word size "));
                return null;
            }
            zw4Var = zw4.h;
        }
        zo4 zo4Var = new zo4(zw4Var);
        int i4 = i / i2;
        int[] iArr = new int[i4];
        int i5 = bk0Var.b / i2;
        for (int i6 = 0; i6 < i5; i6++) {
            int i7 = 0;
            for (int i8 = 0; i8 < i2; i8++) {
                i7 |= bk0Var.d((i6 * i2) + i8) ? 1 << ((i2 - i8) - 1) : 0;
            }
            iArr[i6] = i7;
        }
        zo4Var.S(iArr, i4 - i3);
        bk0 bk0Var2 = new bk0();
        bk0Var2.b(0, i % i2);
        for (int i9 = 0; i9 < i4; i9++) {
            bk0Var2.b(iArr[i9], i2);
        }
        return bk0Var2;
    }

    public static bk0 c(bk0 bk0Var, int i) {
        bk0 bk0Var2 = new bk0();
        int i2 = bk0Var.b;
        int i3 = (1 << i) - 2;
        int i4 = 0;
        while (i4 < i2) {
            int i5 = 0;
            for (int i6 = 0; i6 < i; i6++) {
                int i7 = i4 + i6;
                if (i7 >= i2 || bk0Var.d(i7)) {
                    i5 |= 1 << ((i - 1) - i6);
                }
            }
            int i8 = i5 & i3;
            if (i8 == i3) {
                bk0Var2.b(i8, i);
            } else if (i8 == 0) {
                bk0Var2.b(i5 | 1, i);
            } else {
                bk0Var2.b(i5, i);
                i4 += i;
            }
            i4--;
            i4 += i;
        }
        return bk0Var2;
    }
}
