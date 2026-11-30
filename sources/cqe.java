// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public abstract class cqe {
    public static boolean a(i18 i18Var, hl4 hl4Var, int i, w11 w11Var) {
        long C = i18Var.C();
        long j = C >>> 16;
        if (j != i) {
            return false;
        }
        boolean z = (j & 1) == 1;
        int i2 = (int) ((C >> 12) & 15);
        int i3 = (int) ((C >> 8) & 15);
        int i4 = (int) ((C >> 4) & 15);
        int i5 = (int) ((C >> 1) & 7);
        boolean z2 = (C & 1) == 1;
        if (i4 <= 7) {
            if (i4 != hl4Var.g - 1) {
                return false;
            }
        } else if (i4 > 10 || hl4Var.g != 2) {
            return false;
        }
        if ((i5 != 0 && i5 != hl4Var.i) || z2) {
            return false;
        }
        try {
            long I = i18Var.I();
            if (!z) {
                I *= hl4Var.b;
            }
            long j2 = hl4Var.j;
            if (j2 != 0 && I > j2) {
                return false;
            }
            w11Var.a = I;
            int b = b(i2, i18Var);
            long j3 = hl4Var.j;
            boolean z3 = j3 == 0 || I + ((long) b) >= j3;
            if (b == -1) {
                return false;
            }
            if ((!z3 && b < hl4Var.a) || b > hl4Var.b) {
                return false;
            }
            int i6 = hl4Var.e;
            if (i3 != 0) {
                if (i3 <= 11) {
                    if (i3 != hl4Var.f) {
                        return false;
                    }
                } else if (i3 != 12) {
                    if (i3 > 14) {
                        return false;
                    }
                    int H = i18Var.H();
                    if (i3 == 14) {
                        H *= 10;
                    }
                    if (H != i6) {
                        return false;
                    }
                } else if (i18Var.A() * 1000 != i6) {
                    return false;
                }
            }
            int A = i18Var.A();
            int i7 = i18Var.b;
            byte[] bArr = i18Var.a;
            int i8 = i7 - 1;
            int i9 = 0;
            for (int i10 = i18Var.b; i10 < i8; i10++) {
                i9 = egc.l[i9 ^ (bArr[i10] & 255)];
            }
            String str = egc.a;
            if (A != i9) {
                return false;
            }
            if (i18Var.a() != 0) {
                int j4 = i18Var.j();
                if ((j4 & 128) != 0) {
                    return false;
                }
                int i11 = (j4 & lq7.J1) >> 1;
                if ((i11 >= 2 && i11 <= 7) || (i11 >= 13 && i11 <= 31)) {
                    xjd.e("FlacFrameReader", "Ignoring frame where first subframe has a reserved type: " + i11);
                    return false;
                }
            }
            return true;
        } catch (NumberFormatException unused) {
            return false;
        }
    }

    public static int b(int i, i18 i18Var) {
        int i2;
        int i3;
        int A;
        switch (i) {
            case 1:
                return lq7.V2;
            case 2:
            case 3:
            case 4:
            case 5:
                i2 = i - 2;
                i3 = 576;
                return i3 << i2;
            case 6:
                A = i18Var.A();
                return A + 1;
            case 7:
                A = i18Var.H();
                return A + 1;
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
                i2 = i - 8;
                i3 = 256;
                return i3 << i2;
            default:
                return -1;
        }
    }
}
