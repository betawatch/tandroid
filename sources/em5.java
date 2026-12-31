// default package

import java.lang.reflect.Array;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class em5 extends f17 {
    public il0 I;

    /* JADX WARN: Removed duplicated region for block: B:38:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00c3  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:38:0x00bc -> B:33:0x0092). Please report as a decompilation issue!!! */
    @Override // f17
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final il0 G() {
        int i;
        int i2;
        il0 il0Var = this.I;
        if (il0Var != null) {
            return il0Var;
        }
        mm6 mm6Var = (mm6) this.b;
        int i3 = mm6Var.a;
        int i4 = mm6Var.b;
        if (i3 < 40 || i4 < 40) {
            il0 G = super.G();
            this.I = G;
            return G;
        }
        byte[] a = mm6Var.a();
        int i5 = i3 >> 3;
        if ((i3 & 7) != 0) {
            i5++;
        }
        int i6 = i4 >> 3;
        if ((i4 & 7) != 0) {
            i6++;
        }
        int i7 = i4 - 8;
        int i8 = i3 - 8;
        boolean z = true;
        int i9 = 0;
        int[][] iArr = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, i6, i5);
        int i10 = 0;
        while (true) {
            int i11 = 8;
            if (i10 >= i6) {
                break;
            }
            int i12 = i10 << 3;
            if (i12 > i7) {
                i12 = i7;
            }
            boolean z2 = z;
            int i13 = i9;
            while (i13 < i5) {
                int i14 = i13 << 3;
                if (i14 > i8) {
                    i14 = i8;
                }
                int i15 = (i12 * i3) + i14;
                int i16 = 0;
                int i17 = 0;
                int i18 = ws7.d4;
                int i19 = 0;
                while (i16 < i11) {
                    i = i18;
                    int i20 = i19;
                    int i21 = 0;
                    while (i21 < i11) {
                        int i22 = a[i15 + i21] & 255;
                        i17 += i22;
                        i = Math.min(i, i22);
                        i20 = Math.max(i20, i22);
                        i21++;
                        i16 = i16;
                        i11 = 8;
                    }
                    int i23 = i16;
                    int i24 = i20;
                    if (i24 - i > 24) {
                        i2 = i23 + 1;
                        i15 += i3;
                        i19 = i24;
                        break;
                    }
                    i15 += i3;
                    i19 = i24;
                    i16 = i23 + 1;
                    i18 = i;
                    i11 = 8;
                }
                int i25 = i11;
                i = i18;
                if (i16 >= i25) {
                    int i26 = 0;
                    while (i26 < i25) {
                        i17 += a[i15 + i26] & 255;
                        i26++;
                        i16 = i16;
                        i25 = 8;
                    }
                    i2 = i16 + 1;
                    i15 += i3;
                    i16 = i2;
                    i25 = 8;
                    if (i16 >= i25) {
                        int i27 = i17 >> 6;
                        if (i19 - i <= 24) {
                            i27 = i / 2;
                            if (i10 > 0 && i13 > 0) {
                                int[] iArr2 = iArr[i10 - 1];
                                int i28 = i13 - 1;
                                int i29 = ((iArr2[i13] + (iArr[i10][i28] << 1)) + iArr2[i28]) / 4;
                                if (i < i29) {
                                    i27 = i29;
                                }
                            }
                        }
                        iArr[i10][i13] = i27;
                        i13++;
                        i11 = 8;
                    }
                }
            }
            i10++;
            z = z2;
            i9 = 0;
        }
        boolean z3 = z;
        il0 il0Var2 = new il0(i3, i4);
        int[] iArr3 = il0Var2.d;
        int i30 = il0Var2.c;
        int i31 = 0;
        while (i31 < i6) {
            int i32 = i31 << 3;
            if (i32 > i7) {
                i32 = i7;
            }
            int min = i31 < 2 ? 2 : Math.min(i31, i6 - 3);
            int i33 = 0;
            while (i33 < i5) {
                int i34 = i33 << 3;
                if (i34 > i8) {
                    i34 = i8;
                }
                int i35 = i3;
                int[] iArr4 = iArr3;
                int min2 = i33 < 2 ? 2 : Math.min(i33, i5 - 3);
                int i36 = -2;
                int i37 = 0;
                for (int i38 = 2; i36 <= i38; i38 = 2) {
                    int[] iArr5 = iArr[min + i36];
                    i37 = iArr5[min2 - 2] + iArr5[min2 - 1] + iArr5[min2] + iArr5[min2 + 1] + iArr5[min2 + 2] + i37;
                    i36++;
                }
                int i39 = (i37 / 25) + 1;
                int i40 = i34 & 31;
                int i41 = (i32 * i30) + (i34 >>> 5);
                int i42 = i5;
                boolean z4 = i40 > 24 ? z3 : false;
                int i43 = 32 - i40;
                int i44 = (i32 * i35) + i34;
                int i45 = 0;
                while (i45 < 8) {
                    int c0 = f17.c0(i44, i39, a);
                    iArr4[i41] = iArr4[i41] | (c0 << i40);
                    if (z4) {
                        int i46 = i41 + 1;
                        iArr4[i46] = iArr4[i46] | (c0 >>> i43);
                    }
                    i45++;
                    i44 += i35;
                    i41 += i30;
                }
                i33++;
                i3 = i35;
                iArr3 = iArr4;
                i5 = i42;
            }
            i31++;
            iArr3 = iArr3;
        }
        this.I = il0Var2;
        return il0Var2;
    }
}
