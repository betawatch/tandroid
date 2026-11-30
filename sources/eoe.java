// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public abstract class eoe {
    public static boolean a(b08 b08Var, cl4 cl4Var, int i, w11 w11Var) {
        long C = b08Var.C();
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
            if (i4 != cl4Var.g - 1) {
                return false;
            }
        } else if (i4 > 10 || cl4Var.g != 2) {
            return false;
        }
        if ((i5 != 0 && i5 != cl4Var.i) || z2) {
            return false;
        }
        try {
            long I = b08Var.I();
            if (!z) {
                I *= cl4Var.b;
            }
            long j2 = cl4Var.j;
            if (j2 != 0 && I > j2) {
                return false;
            }
            w11Var.a = I;
            int b = b(i2, b08Var);
            long j3 = cl4Var.j;
            boolean z3 = j3 == 0 || I + ((long) b) >= j3;
            if (b == -1) {
                return false;
            }
            if ((!z3 && b < cl4Var.a) || b > cl4Var.b) {
                return false;
            }
            int i6 = cl4Var.e;
            if (i3 != 0) {
                if (i3 <= 11) {
                    if (i3 != cl4Var.f) {
                        return false;
                    }
                } else if (i3 != 12) {
                    if (i3 > 14) {
                        return false;
                    }
                    int H = b08Var.H();
                    if (i3 == 14) {
                        H *= 10;
                    }
                    if (H != i6) {
                        return false;
                    }
                } else if (b08Var.A() * 1000 != i6) {
                    return false;
                }
            }
            int A = b08Var.A();
            int i7 = b08Var.b;
            byte[] bArr = b08Var.a;
            int i8 = i7 - 1;
            int i9 = 0;
            for (int i10 = b08Var.b; i10 < i8; i10++) {
                i9 = xec.l[i9 ^ (bArr[i10] & 255)];
            }
            String str = xec.a;
            if (A != i9) {
                return false;
            }
            if (b08Var.a() != 0) {
                int j4 = b08Var.j();
                if ((j4 & 128) != 0) {
                    return false;
                }
                int i11 = (j4 & ep7.J1) >> 1;
                if ((i11 >= 2 && i11 <= 7) || (i11 >= 13 && i11 <= 31)) {
                    bid.e("FlacFrameReader", "Ignoring frame where first subframe has a reserved type: " + i11);
                    return false;
                }
            }
            return true;
        } catch (NumberFormatException unused) {
            return false;
        }
    }

    public static int b(int i, b08 b08Var) {
        int i2;
        int i3;
        int A;
        switch (i) {
            case 1:
                return ep7.V2;
            case 2:
            case 3:
            case 4:
            case 5:
                i2 = i - 2;
                i3 = 576;
                return i3 << i2;
            case 6:
                A = b08Var.A();
                return A + 1;
            case 7:
                A = b08Var.H();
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
