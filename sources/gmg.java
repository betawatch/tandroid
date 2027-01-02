// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class gmg {
    public static final int[] a = {4, 6, 6, 8, 8, 8, 8, 8, 8, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12};

    public static void a(gl0 gl0Var, int i, int i2) {
        for (int i3 = 0; i3 < i2; i3 += 2) {
            int i4 = i - i3;
            int i5 = i4;
            while (true) {
                int i6 = i + i3;
                if (i5 <= i6) {
                    gl0Var.d(i5, i4);
                    gl0Var.d(i5, i6);
                    gl0Var.d(i4, i5);
                    gl0Var.d(i6, i5);
                    i5++;
                }
            }
        }
        int i7 = i - i2;
        gl0Var.d(i7, i7);
        int i8 = i7 + 1;
        gl0Var.d(i8, i7);
        gl0Var.d(i7, i8);
        int i9 = i + i2;
        gl0Var.d(i9, i7);
        gl0Var.d(i9, i8);
        gl0Var.d(i9, i9 - 1);
    }

    public static fl0 b(fl0 fl0Var, int i, int i2) {
        uv4 uv4Var;
        int i3 = fl0Var.b / i2;
        if (i2 == 4) {
            uv4Var = uv4.k;
        } else if (i2 == 6) {
            uv4Var = uv4.j;
        } else if (i2 == 8) {
            uv4Var = uv4.m;
        } else if (i2 == 10) {
            uv4Var = uv4.i;
        } else {
            if (i2 != 12) {
                ld6.l(dja.j(i2, "Unsupported word size "));
                return null;
            }
            uv4Var = uv4.h;
        }
        lq8 lq8Var = new lq8(uv4Var);
        int i4 = i / i2;
        int[] iArr = new int[i4];
        int i5 = fl0Var.b / i2;
        for (int i6 = 0; i6 < i5; i6++) {
            int i7 = 0;
            for (int i8 = 0; i8 < i2; i8++) {
                i7 |= fl0Var.d((i6 * i2) + i8) ? 1 << ((i2 - i8) - 1) : 0;
            }
            iArr[i6] = i7;
        }
        lq8Var.t(iArr, i4 - i3);
        fl0 fl0Var2 = new fl0();
        fl0Var2.b(0, i % i2);
        for (int i9 = 0; i9 < i4; i9++) {
            fl0Var2.b(iArr[i9], i2);
        }
        return fl0Var2;
    }

    public static fl0 c(fl0 fl0Var, int i) {
        fl0 fl0Var2 = new fl0();
        int i2 = fl0Var.b;
        int i3 = (1 << i) - 2;
        int i4 = 0;
        while (i4 < i2) {
            int i5 = 0;
            for (int i6 = 0; i6 < i; i6++) {
                int i7 = i4 + i6;
                if (i7 >= i2 || fl0Var.d(i7)) {
                    i5 |= 1 << ((i - 1) - i6);
                }
            }
            int i8 = i5 & i3;
            if (i8 == i3) {
                fl0Var2.b(i8, i);
            } else if (i8 == 0) {
                fl0Var2.b(i5 | 1, i);
            } else {
                fl0Var2.b(i5, i);
                i4 += i;
            }
            i4--;
            i4 += i;
        }
        return fl0Var2;
    }
}
