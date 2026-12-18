// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class tr4 {
    public final fk0 a;
    public final jk0 b;
    public gk0 c;
    public final int d;

    public tr4(hk0 hk0Var, jk0 jk0Var, long j, long j2, long j3, long j4, long j5, int i) {
        this.b = jk0Var;
        this.d = i;
        this.a = new fk0(hk0Var, j, j2, j3, j4, j5);
    }

    public static int b(int i, byte[] bArr) {
        return ((bArr[i] & 255) << 24) | ((bArr[i + 1] & 255) << 16) | ((bArr[i + 2] & 255) << 8) | (bArr[i + 3] & 255);
    }

    public static int c(tf3 tf3Var, long j, w31 w31Var) {
        if (j == tf3Var.d) {
            return 0;
        }
        w31Var.a = j;
        return 1;
    }

    public final int a(tf3 tf3Var, w31 w31Var) {
        boolean z;
        while (true) {
            gk0 gk0Var = this.c;
            gk0Var.getClass();
            long j = gk0Var.f;
            long j2 = gk0Var.g;
            long j3 = gk0Var.h;
            long j4 = j2 - j;
            long j5 = this.d;
            jk0 jk0Var = this.b;
            if (j4 <= j5) {
                this.c = null;
                jk0Var.e();
                return c(tf3Var, j, w31Var);
            }
            long j6 = j3 - tf3Var.d;
            if (j6 < 0 || j6 > 262144) {
                z = false;
            } else {
                tf3Var.h((int) j6, false);
                z = true;
            }
            if (!z) {
                return c(tf3Var, j3, w31Var);
            }
            tf3Var.f = 0;
            ik0 c = jk0Var.c(tf3Var, gk0Var.b);
            int i = c.a;
            long j7 = c.b;
            long j8 = c.c;
            if (i == -3) {
                this.c = null;
                jk0Var.e();
                return c(tf3Var, j3, w31Var);
            }
            if (i == -2) {
                gk0Var.d = j7;
                gk0Var.f = j8;
                gk0Var.h = gk0.a(gk0Var.b, j7, gk0Var.e, j8, gk0Var.g, gk0Var.c);
            } else {
                if (i != -1) {
                    if (i != 0) {
                        wzb.b("Invalid case");
                        return 0;
                    }
                    long j9 = j8 - tf3Var.d;
                    if (j9 >= 0 && j9 <= 262144) {
                        tf3Var.h((int) j9, false);
                    }
                    this.c = null;
                    jk0Var.e();
                    return c(tf3Var, j8, w31Var);
                }
                gk0Var.e = j7;
                gk0Var.g = j8;
                gk0Var.h = gk0.a(gk0Var.b, gk0Var.d, j7, gk0Var.f, j8, gk0Var.c);
            }
        }
    }

    public final void d(long j) {
        gk0 gk0Var = this.c;
        if (gk0Var == null || gk0Var.a != j) {
            fk0 fk0Var = this.a;
            this.c = new gk0(j, fk0Var.a.c(j), fk0Var.c, fk0Var.d, fk0Var.e, fk0Var.f);
        }
    }
}
