// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class qk4 {
    public final bk0 a;
    public final fk0 b;
    public ck0 c;
    public final int d;

    public qk4(dk0 dk0Var, fk0 fk0Var, long j, long j2, long j3, long j4, long j5, int i) {
        this.b = fk0Var;
        this.d = i;
        this.a = new bk0(dk0Var, j, j2, j3, j4, j5);
    }

    public static int b(int i, byte[] bArr) {
        return ((bArr[i] & 255) << 24) | ((bArr[i + 1] & 255) << 16) | ((bArr[i + 2] & 255) << 8) | (bArr[i + 3] & 255);
    }

    public static int c(ab3 ab3Var, long j, y21 y21Var) {
        if (j == ab3Var.d) {
            return 0;
        }
        y21Var.a = j;
        return 1;
    }

    public final int a(ab3 ab3Var, y21 y21Var) {
        boolean z;
        while (true) {
            ck0 ck0Var = this.c;
            ck0Var.getClass();
            long j = ck0Var.f;
            long j2 = ck0Var.g;
            long j3 = ck0Var.h;
            long j4 = j2 - j;
            long j5 = this.d;
            fk0 fk0Var = this.b;
            if (j4 <= j5) {
                this.c = null;
                fk0Var.d();
                return c(ab3Var, j, y21Var);
            }
            long j6 = j3 - ab3Var.d;
            if (j6 < 0 || j6 > 262144) {
                z = false;
            } else {
                ab3Var.h((int) j6, false);
                z = true;
            }
            if (!z) {
                return c(ab3Var, j3, y21Var);
            }
            ab3Var.f = 0;
            ek0 a = fk0Var.a(ab3Var, ck0Var.b);
            int i = a.a;
            long j7 = a.b;
            long j8 = a.c;
            if (i == -3) {
                this.c = null;
                fk0Var.d();
                return c(ab3Var, j3, y21Var);
            }
            if (i == -2) {
                ck0Var.d = j7;
                ck0Var.f = j8;
                ck0Var.h = ck0.a(ck0Var.b, j7, ck0Var.e, j8, ck0Var.g, ck0Var.c);
            } else {
                if (i != -1) {
                    if (i != 0) {
                        fce.b("Invalid case");
                        return 0;
                    }
                    long j9 = j8 - ab3Var.d;
                    if (j9 >= 0 && j9 <= 262144) {
                        ab3Var.h((int) j9, false);
                    }
                    this.c = null;
                    fk0Var.d();
                    return c(ab3Var, j8, y21Var);
                }
                ck0Var.e = j7;
                ck0Var.g = j8;
                ck0Var.h = ck0.a(ck0Var.b, ck0Var.d, j7, ck0Var.f, j8, ck0Var.c);
            }
        }
    }

    public final void d(long j) {
        ck0 ck0Var = this.c;
        if (ck0Var == null || ck0Var.a != j) {
            bk0 bk0Var = this.a;
            this.c = new ck0(j, bk0Var.a.g(j), bk0Var.c, bk0Var.d, bk0Var.e, bk0Var.f);
        }
    }
}
