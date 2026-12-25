// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public abstract class t9f {
    public static boolean a(yd8 yd8Var, bt4 bt4Var, int i, u41 u41Var) {
        long C = yd8Var.C();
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
            if (i4 != bt4Var.g - 1) {
                return false;
            }
        } else if (i4 > 10 || bt4Var.g != 2) {
            return false;
        }
        if ((i5 != 0 && i5 != bt4Var.i) || z2) {
            return false;
        }
        try {
            long I = yd8Var.I();
            if (!z) {
                I *= bt4Var.b;
            }
            long j2 = bt4Var.j;
            if (j2 != 0 && I > j2) {
                return false;
            }
            u41Var.a = I;
            int b = b(i2, yd8Var);
            long j3 = bt4Var.j;
            boolean z3 = j3 == 0 || I + ((long) b) >= j3;
            if (b == -1) {
                return false;
            }
            if ((!z3 && b < bt4Var.a) || b > bt4Var.b) {
                return false;
            }
            int i6 = bt4Var.e;
            if (i3 != 0) {
                if (i3 <= 11) {
                    if (i3 != bt4Var.f) {
                        return false;
                    }
                } else if (i3 != 12) {
                    if (i3 > 14) {
                        return false;
                    }
                    int H = yd8Var.H();
                    if (i3 == 14) {
                        H *= 10;
                    }
                    if (H != i6) {
                        return false;
                    }
                } else if (yd8Var.A() * 1000 != i6) {
                    return false;
                }
            }
            int A = yd8Var.A();
            int i7 = yd8Var.b;
            byte[] bArr = yd8Var.a;
            int i8 = i7 - 1;
            int i9 = 0;
            for (int i10 = yd8Var.b; i10 < i8; i10++) {
                i9 = swc.l[i9 ^ (bArr[i10] & 255)];
            }
            String str = swc.a;
            if (A != i9) {
                return false;
            }
            if (yd8Var.a() != 0) {
                int j4 = yd8Var.j();
                if ((j4 & 128) != 0) {
                    return false;
                }
                int i11 = (j4 & v28.J1) >> 1;
                if ((i11 >= 2 && i11 <= 7) || (i11 >= 13 && i11 <= 31)) {
                    b2e.f("FlacFrameReader", "Ignoring frame where first subframe has a reserved type: " + i11);
                    return false;
                }
            }
            return true;
        } catch (NumberFormatException unused) {
            return false;
        }
    }

    public static int b(int i, yd8 yd8Var) {
        int i2;
        int i3;
        int A;
        switch (i) {
            case 1:
                return v28.V2;
            case 2:
            case 3:
            case 4:
            case 5:
                i2 = i - 2;
                i3 = 576;
                return i3 << i2;
            case 6:
                A = yd8Var.A();
                return A + 1;
            case 7:
                A = yd8Var.H();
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
