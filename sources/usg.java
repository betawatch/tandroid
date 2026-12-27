// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class usg {
    public static boolean a(td8 td8Var, us4 us4Var, int i, p41 p41Var) {
        long C = td8Var.C();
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
            if (i4 != us4Var.g - 1) {
                return false;
            }
        } else if (i4 > 10 || us4Var.g != 2) {
            return false;
        }
        if ((i5 != 0 && i5 != us4Var.i) || z2) {
            return false;
        }
        try {
            long I = td8Var.I();
            if (!z) {
                I *= us4Var.b;
            }
            long j2 = us4Var.j;
            if (j2 != 0 && I > j2) {
                return false;
            }
            p41Var.a = I;
            int b = b(i2, td8Var);
            long j3 = us4Var.j;
            boolean z3 = j3 == 0 || I + ((long) b) >= j3;
            if (b == -1) {
                return false;
            }
            if ((!z3 && b < us4Var.a) || b > us4Var.b) {
                return false;
            }
            int i6 = us4Var.e;
            if (i3 != 0) {
                if (i3 <= 11) {
                    if (i3 != us4Var.f) {
                        return false;
                    }
                } else if (i3 != 12) {
                    if (i3 > 14) {
                        return false;
                    }
                    int H = td8Var.H();
                    if (i3 == 14) {
                        H *= 10;
                    }
                    if (H != i6) {
                        return false;
                    }
                } else if (td8Var.A() * 1000 != i6) {
                    return false;
                }
            }
            int A = td8Var.A();
            int i7 = td8Var.b;
            byte[] bArr = td8Var.a;
            int i8 = i7 - 1;
            int i9 = 0;
            for (int i10 = td8Var.b; i10 < i8; i10++) {
                i9 = ufe.l[i9 ^ (bArr[i10] & 255)];
            }
            String str = ufe.a;
            if (A != i9) {
                return false;
            }
            if (td8Var.a() != 0) {
                int j4 = td8Var.j();
                if ((j4 & 128) != 0) {
                    return false;
                }
                int i11 = (j4 & q28.J1) >> 1;
                if ((i11 >= 2 && i11 <= 7) || (i11 >= 13 && i11 <= 31)) {
                    flf.f("FlacFrameReader", "Ignoring frame where first subframe has a reserved type: " + i11);
                    return false;
                }
            }
            return true;
        } catch (NumberFormatException unused) {
            return false;
        }
    }

    public static int b(int i, td8 td8Var) {
        int i2;
        int i3;
        int A;
        switch (i) {
            case 1:
                return q28.V2;
            case 2:
            case 3:
            case 4:
            case 5:
                i2 = i - 2;
                i3 = 576;
                return i3 << i2;
            case 6:
                A = td8Var.A();
                return A + 1;
            case 7:
                A = td8Var.H();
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
