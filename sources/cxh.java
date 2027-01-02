// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class cxh {
    public static boolean a(r18 r18Var, tk4 tk4Var, int i, y21 y21Var) {
        long C = r18Var.C();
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
            if (i4 != tk4Var.g - 1) {
                return false;
            }
        } else if (i4 > 10 || tk4Var.g != 2) {
            return false;
        }
        if ((i5 != 0 && i5 != tk4Var.i) || z2) {
            return false;
        }
        try {
            long I = r18Var.I();
            if (!z) {
                I *= tk4Var.b;
            }
            long j2 = tk4Var.j;
            if (j2 != 0 && I > j2) {
                return false;
            }
            y21Var.a = I;
            int b = b(i2, r18Var);
            long j3 = tk4Var.j;
            boolean z3 = j3 == 0 || I + ((long) b) >= j3;
            if (b == -1) {
                return false;
            }
            if ((!z3 && b < tk4Var.a) || b > tk4Var.b) {
                return false;
            }
            int i6 = tk4Var.e;
            if (i3 != 0) {
                if (i3 <= 11) {
                    if (i3 != tk4Var.f) {
                        return false;
                    }
                } else if (i3 != 12) {
                    if (i3 > 14) {
                        return false;
                    }
                    int H = r18Var.H();
                    if (i3 == 14) {
                        H *= 10;
                    }
                    if (H != i6) {
                        return false;
                    }
                } else if (r18Var.A() * 1000 != i6) {
                    return false;
                }
            }
            int A = r18Var.A();
            int i7 = r18Var.b;
            byte[] bArr = r18Var.a;
            int i8 = i7 - 1;
            int i9 = 0;
            for (int i10 = r18Var.b; i10 < i8; i10++) {
                i9 = ojf.l[i9 ^ (bArr[i10] & 255)];
            }
            String str = ojf.a;
            if (A != i9) {
                return false;
            }
            if (r18Var.a() != 0) {
                int j4 = r18Var.j();
                if ((j4 & 128) != 0) {
                    return false;
                }
                int i11 = (j4 & jq7.J1) >> 1;
                if ((i11 >= 2 && i11 <= 7) || (i11 >= 13 && i11 <= 31)) {
                    dog.f("FlacFrameReader", "Ignoring frame where first subframe has a reserved type: " + i11);
                    return false;
                }
            }
            return true;
        } catch (NumberFormatException unused) {
            return false;
        }
    }

    public static int b(int i, r18 r18Var) {
        int i2;
        int i3;
        int A;
        switch (i) {
            case 1:
                return jq7.V2;
            case 2:
            case 3:
            case 4:
            case 5:
                i2 = i - 2;
                i3 = 576;
                return i3 << i2;
            case 6:
                A = r18Var.A();
                return A + 1;
            case 7:
                A = r18Var.H();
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
