// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class ljf {
    public static final int[] a = {4, 6, 6, 8, 8, 8, 8, 8, 8, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12};

    public static void a(jm0 jm0Var, int i, int i2) {
        for (int i3 = 0; i3 < i2; i3 += 2) {
            int i4 = i - i3;
            int i5 = i4;
            while (true) {
                int i6 = i + i3;
                if (i5 <= i6) {
                    jm0Var.d(i5, i4);
                    jm0Var.d(i5, i6);
                    jm0Var.d(i4, i5);
                    jm0Var.d(i6, i5);
                    i5++;
                }
            }
        }
        int i7 = i - i2;
        jm0Var.d(i7, i7);
        int i8 = i7 + 1;
        jm0Var.d(i8, i7);
        jm0Var.d(i7, i8);
        int i9 = i + i2;
        jm0Var.d(i9, i7);
        jm0Var.d(i9, i8);
        jm0Var.d(i9, i9 - 1);
    }

    public static im0 b(im0 im0Var, int i, int i2) {
        d45 d45Var;
        int i3 = im0Var.b / i2;
        if (i2 == 4) {
            d45Var = d45.k;
        } else if (i2 == 6) {
            d45Var = d45.j;
        } else if (i2 == 8) {
            d45Var = d45.m;
        } else if (i2 == 10) {
            d45Var = d45.i;
        } else {
            if (i2 != 12) {
                no6.j(uwb.i(i2, "Unsupported word size "));
                return null;
            }
            d45Var = d45.h;
        }
        ts4 ts4Var = new ts4(d45Var);
        int i4 = i / i2;
        int[] iArr = new int[i4];
        int i5 = im0Var.b / i2;
        for (int i6 = 0; i6 < i5; i6++) {
            int i7 = 0;
            for (int i8 = 0; i8 < i2; i8++) {
                i7 |= im0Var.d((i6 * i2) + i8) ? 1 << ((i2 - i8) - 1) : 0;
            }
            iArr[i6] = i7;
        }
        ts4Var.T(iArr, i4 - i3);
        im0 im0Var2 = new im0();
        im0Var2.b(0, i % i2);
        for (int i9 = 0; i9 < i4; i9++) {
            im0Var2.b(iArr[i9], i2);
        }
        return im0Var2;
    }

    public static im0 c(im0 im0Var, int i) {
        im0 im0Var2 = new im0();
        int i2 = im0Var.b;
        int i3 = (1 << i) - 2;
        int i4 = 0;
        while (i4 < i2) {
            int i5 = 0;
            for (int i6 = 0; i6 < i; i6++) {
                int i7 = i4 + i6;
                if (i7 >= i2 || im0Var.d(i7)) {
                    i5 |= 1 << ((i - 1) - i6);
                }
            }
            int i8 = i5 & i3;
            if (i8 == i3) {
                im0Var2.b(i8, i);
            } else if (i8 == 0) {
                im0Var2.b(i5 | 1, i);
            } else {
                im0Var2.b(i5, i);
                i4 += i;
            }
            i4--;
            i4 += i;
        }
        return im0Var2;
    }
}
