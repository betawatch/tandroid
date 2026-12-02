// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public abstract class ikd {
    public static final int[] a = {4, 6, 6, 8, 8, 8, 8, 8, 8, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12};

    public static void a(pk0 pk0Var, int i, int i2) {
        for (int i3 = 0; i3 < i2; i3 += 2) {
            int i4 = i - i3;
            int i5 = i4;
            while (true) {
                int i6 = i + i3;
                if (i5 <= i6) {
                    pk0Var.c(i5, i4);
                    pk0Var.c(i5, i6);
                    pk0Var.c(i4, i5);
                    pk0Var.c(i6, i5);
                    i5++;
                }
            }
        }
        int i7 = i - i2;
        pk0Var.c(i7, i7);
        int i8 = i7 + 1;
        pk0Var.c(i8, i7);
        pk0Var.c(i7, i8);
        int i9 = i + i2;
        pk0Var.c(i9, i7);
        pk0Var.c(i9, i8);
        pk0Var.c(i9, i9 - 1);
    }

    public static ok0 b(ok0 ok0Var, int i, int i2) {
        ux4 ux4Var;
        int i3 = ok0Var.b / i2;
        if (i2 == 4) {
            ux4Var = ux4.k;
        } else if (i2 == 6) {
            ux4Var = ux4.j;
        } else if (i2 == 8) {
            ux4Var = ux4.m;
        } else if (i2 == 10) {
            ux4Var = ux4.i;
        } else {
            if (i2 != 12) {
                of6.i(dn9.k(i2, "Unsupported word size "));
                return null;
            }
            ux4Var = ux4.h;
        }
        tp4 tp4Var = new tp4(ux4Var);
        int i4 = i / i2;
        int[] iArr = new int[i4];
        int i5 = ok0Var.b / i2;
        for (int i6 = 0; i6 < i5; i6++) {
            int i7 = 0;
            for (int i8 = 0; i8 < i2; i8++) {
                i7 |= ok0Var.d((i6 * i2) + i8) ? 1 << ((i2 - i8) - 1) : 0;
            }
            iArr[i6] = i7;
        }
        tp4Var.W(iArr, i4 - i3);
        ok0 ok0Var2 = new ok0();
        ok0Var2.b(0, i % i2);
        for (int i9 = 0; i9 < i4; i9++) {
            ok0Var2.b(iArr[i9], i2);
        }
        return ok0Var2;
    }

    public static ok0 c(ok0 ok0Var, int i) {
        ok0 ok0Var2 = new ok0();
        int i2 = ok0Var.b;
        int i3 = (1 << i) - 2;
        int i4 = 0;
        while (i4 < i2) {
            int i5 = 0;
            for (int i6 = 0; i6 < i; i6++) {
                int i7 = i4 + i6;
                if (i7 >= i2 || ok0Var.d(i7)) {
                    i5 |= 1 << ((i - 1) - i6);
                }
            }
            int i8 = i5 & i3;
            if (i8 == i3) {
                ok0Var2.b(i8, i);
            } else if (i8 == 0) {
                ok0Var2.b(i5 | 1, i);
            } else {
                ok0Var2.b(i5, i);
                i4 += i;
            }
            i4--;
            i4 += i;
        }
        return ok0Var2;
    }
}
