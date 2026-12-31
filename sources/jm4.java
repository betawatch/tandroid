// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class jm4 {
    public final ck0 a;
    public final gk0 b;
    public dk0 c;
    public final int d;

    public jm4(ek0 ek0Var, gk0 gk0Var, long j, long j2, long j3, long j4, long j5, int i) {
        this.b = gk0Var;
        this.d = i;
        this.a = new ck0(ek0Var, j, j2, j3, j4, j5);
    }

    public static int b(int i, byte[] bArr) {
        return ((bArr[i] & 255) << 24) | ((bArr[i + 1] & 255) << 16) | ((bArr[i + 2] & 255) << 8) | (bArr[i + 3] & 255);
    }

    public static int c(ec3 ec3Var, long j, d31 d31Var) {
        if (j == ec3Var.d) {
            return 0;
        }
        d31Var.a = j;
        return 1;
    }

    public final int a(ec3 ec3Var, d31 d31Var) {
        boolean z;
        while (true) {
            dk0 dk0Var = this.c;
            dk0Var.getClass();
            long j = dk0Var.f;
            long j2 = dk0Var.g;
            long j3 = dk0Var.h;
            long j4 = j2 - j;
            long j5 = this.d;
            gk0 gk0Var = this.b;
            if (j4 <= j5) {
                this.c = null;
                gk0Var.c();
                return c(ec3Var, j, d31Var);
            }
            long j6 = j3 - ec3Var.d;
            if (j6 < 0 || j6 > 262144) {
                z = false;
            } else {
                ec3Var.j((int) j6, false);
                z = true;
            }
            if (!z) {
                return c(ec3Var, j3, d31Var);
            }
            ec3Var.f = 0;
            fk0 b = gk0Var.b(ec3Var, dk0Var.b);
            int i = b.a;
            long j7 = b.b;
            long j8 = b.c;
            if (i == -3) {
                this.c = null;
                gk0Var.c();
                return c(ec3Var, j3, d31Var);
            }
            if (i == -2) {
                dk0Var.d = j7;
                dk0Var.f = j8;
                dk0Var.h = dk0.a(dk0Var.b, j7, dk0Var.e, j8, dk0Var.g, dk0Var.c);
            } else {
                if (i != -1) {
                    if (i != 0) {
                        une.b("Invalid case");
                        return 0;
                    }
                    long j9 = j8 - ec3Var.d;
                    if (j9 >= 0 && j9 <= 262144) {
                        ec3Var.j((int) j9, false);
                    }
                    this.c = null;
                    gk0Var.c();
                    return c(ec3Var, j8, d31Var);
                }
                dk0Var.e = j7;
                dk0Var.g = j8;
                dk0Var.h = dk0.a(dk0Var.b, dk0Var.d, j7, dk0Var.f, j8, dk0Var.c);
            }
        }
    }

    public final void d(long j) {
        dk0 dk0Var = this.c;
        if (dk0Var == null || dk0Var.a != j) {
            ck0 ck0Var = this.a;
            this.c = new dk0(j, ck0Var.a.h(j), ck0Var.c, ck0Var.d, ck0Var.e, ck0Var.f);
        }
    }
}
