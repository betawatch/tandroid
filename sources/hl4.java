// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class hl4 {
    public final kj0 a;
    public final oj0 b;
    public lj0 c;
    public final int d;

    public hl4(mj0 mj0Var, oj0 oj0Var, long j, long j2, long j3, long j4, long j5, int i) {
        this.b = oj0Var;
        this.d = i;
        this.a = new kj0(mj0Var, j, j2, j3, j4, j5);
    }

    public static int b(int i, byte[] bArr) {
        return ((bArr[i] & 255) << 24) | ((bArr[i + 1] & 255) << 16) | ((bArr[i + 2] & 255) << 8) | (bArr[i + 3] & 255);
    }

    public static int c(kc3 kc3Var, long j, v21 v21Var) {
        if (j == kc3Var.d) {
            return 0;
        }
        v21Var.a = j;
        return 1;
    }

    public final int a(kc3 kc3Var, v21 v21Var) {
        boolean z;
        while (true) {
            lj0 lj0Var = this.c;
            lj0Var.getClass();
            long j = lj0Var.f;
            long j2 = lj0Var.g;
            long j3 = lj0Var.h;
            long j4 = j2 - j;
            long j5 = this.d;
            oj0 oj0Var = this.b;
            if (j4 <= j5) {
                this.c = null;
                oj0Var.c();
                return c(kc3Var, j, v21Var);
            }
            long j6 = j3 - kc3Var.d;
            if (j6 < 0 || j6 > 262144) {
                z = false;
            } else {
                kc3Var.m((int) j6, false);
                z = true;
            }
            if (!z) {
                return c(kc3Var, j3, v21Var);
            }
            kc3Var.f = 0;
            nj0 b = oj0Var.b(kc3Var, lj0Var.b);
            int i = b.a;
            long j7 = b.b;
            long j8 = b.c;
            if (i == -3) {
                this.c = null;
                oj0Var.c();
                return c(kc3Var, j3, v21Var);
            }
            if (i == -2) {
                lj0Var.d = j7;
                lj0Var.f = j8;
                lj0Var.h = lj0.a(lj0Var.b, j7, lj0Var.e, j8, lj0Var.g, lj0Var.c);
            } else {
                if (i != -1) {
                    if (i != 0) {
                        okb.g("Invalid case");
                        return 0;
                    }
                    long j9 = j8 - kc3Var.d;
                    if (j9 >= 0 && j9 <= 262144) {
                        kc3Var.m((int) j9, false);
                    }
                    this.c = null;
                    oj0Var.c();
                    return c(kc3Var, j8, v21Var);
                }
                lj0Var.e = j7;
                lj0Var.g = j8;
                lj0Var.h = lj0.a(lj0Var.b, lj0Var.d, j7, lj0Var.f, j8, lj0Var.c);
            }
        }
    }

    public final void d(long j) {
        lj0 lj0Var = this.c;
        if (lj0Var == null || lj0Var.a != j) {
            kj0 kj0Var = this.a;
            this.c = new lj0(j, kj0Var.a.c(j), kj0Var.c, kj0Var.d, kj0Var.e, kj0Var.f);
        }
    }
}
