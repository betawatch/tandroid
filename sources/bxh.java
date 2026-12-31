// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public abstract class bxh {
    public static boolean a(h48 h48Var, mm4 mm4Var, int i, d31 d31Var) {
        long C = h48Var.C();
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
            if (i4 != mm4Var.g - 1) {
                return false;
            }
        } else if (i4 > 10 || mm4Var.g != 2) {
            return false;
        }
        if ((i5 != 0 && i5 != mm4Var.i) || z2) {
            return false;
        }
        try {
            long I = h48Var.I();
            if (!z) {
                I *= mm4Var.b;
            }
            long j2 = mm4Var.j;
            if (j2 != 0 && I > j2) {
                return false;
            }
            d31Var.a = I;
            int b = b(i2, h48Var);
            long j3 = mm4Var.j;
            boolean z3 = j3 == 0 || I + ((long) b) >= j3;
            if (b == -1) {
                return false;
            }
            if ((!z3 && b < mm4Var.a) || b > mm4Var.b) {
                return false;
            }
            int i6 = mm4Var.e;
            if (i3 != 0) {
                if (i3 <= 11) {
                    if (i3 != mm4Var.f) {
                        return false;
                    }
                } else if (i3 != 12) {
                    if (i3 > 14) {
                        return false;
                    }
                    int H = h48Var.H();
                    if (i3 == 14) {
                        H *= 10;
                    }
                    if (H != i6) {
                        return false;
                    }
                } else if (h48Var.A() * 1000 != i6) {
                    return false;
                }
            }
            int A = h48Var.A();
            int i7 = h48Var.b;
            byte[] bArr = h48Var.a;
            int i8 = i7 - 1;
            int i9 = 0;
            for (int i10 = h48Var.b; i10 < i8; i10++) {
                i9 = pjf.l[i9 ^ (bArr[i10] & 255)];
            }
            String str = pjf.a;
            if (A != i9) {
                return false;
            }
            if (h48Var.a() != 0) {
                int j4 = h48Var.j();
                if ((j4 & 128) != 0) {
                    return false;
                }
                int i11 = (j4 & ws7.J1) >> 1;
                if ((i11 >= 2 && i11 <= 7) || (i11 >= 13 && i11 <= 31)) {
                    log.f("FlacFrameReader", "Ignoring frame where first subframe has a reserved type: " + i11);
                    return false;
                }
            }
            return true;
        } catch (NumberFormatException unused) {
            return false;
        }
    }

    public static int b(int i, h48 h48Var) {
        int i2;
        int i3;
        int A;
        switch (i) {
            case 1:
                return ws7.V2;
            case 2:
            case 3:
            case 4:
            case 5:
                i2 = i - 2;
                i3 = 576;
                return i3 << i2;
            case 6:
                A = h48Var.A();
                return A + 1;
            case 7:
                A = h48Var.H();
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
