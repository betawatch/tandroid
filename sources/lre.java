// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public abstract class lre {
    public static boolean a(n28 n28Var, em4 em4Var, int i, h21 h21Var) {
        long C = n28Var.C();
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
            if (i4 != em4Var.g - 1) {
                return false;
            }
        } else if (i4 > 10 || em4Var.g != 2) {
            return false;
        }
        if ((i5 != 0 && i5 != em4Var.i) || z2) {
            return false;
        }
        try {
            long I = n28Var.I();
            if (!z) {
                I *= em4Var.b;
            }
            long j2 = em4Var.j;
            if (j2 != 0 && I > j2) {
                return false;
            }
            h21Var.a = I;
            int b = b(i2, n28Var);
            long j3 = em4Var.j;
            boolean z3 = j3 == 0 || I + ((long) b) >= j3;
            if (b == -1) {
                return false;
            }
            if ((!z3 && b < em4Var.a) || b > em4Var.b) {
                return false;
            }
            int i6 = em4Var.e;
            if (i3 != 0) {
                if (i3 <= 11) {
                    if (i3 != em4Var.f) {
                        return false;
                    }
                } else if (i3 != 12) {
                    if (i3 > 14) {
                        return false;
                    }
                    int H = n28Var.H();
                    if (i3 == 14) {
                        H *= 10;
                    }
                    if (H != i6) {
                        return false;
                    }
                } else if (n28Var.A() * 1000 != i6) {
                    return false;
                }
            }
            int A = n28Var.A();
            int i7 = n28Var.b;
            byte[] bArr = n28Var.a;
            int i8 = i7 - 1;
            int i9 = 0;
            for (int i10 = n28Var.b; i10 < i8; i10++) {
                i9 = mhc.l[i9 ^ (bArr[i10] & 255)];
            }
            String str = mhc.a;
            if (A != i9) {
                return false;
            }
            if (n28Var.a() != 0) {
                int j4 = n28Var.j();
                if ((j4 & 128) != 0) {
                    return false;
                }
                int i11 = (j4 & or7.J1) >> 1;
                if ((i11 >= 2 && i11 <= 7) || (i11 >= 13 && i11 <= 31)) {
                    bld.e("FlacFrameReader", "Ignoring frame where first subframe has a reserved type: " + i11);
                    return false;
                }
            }
            return true;
        } catch (NumberFormatException unused) {
            return false;
        }
    }

    public static int b(int i, n28 n28Var) {
        int i2;
        int i3;
        int A;
        switch (i) {
            case 1:
                return or7.V2;
            case 2:
            case 3:
            case 4:
            case 5:
                i2 = i - 2;
                i3 = 576;
                return i3 << i2;
            case 6:
                A = n28Var.A();
                return A + 1;
            case 7:
                A = n28Var.H();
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
