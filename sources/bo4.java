// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class bo4 {
    public final uj0 a;
    public final yj0 b;
    public vj0 c;
    public final int d;

    public bo4(wj0 wj0Var, yj0 yj0Var, long j, long j2, long j3, long j4, long j5, int i) {
        this.b = yj0Var;
        this.d = i;
        this.a = new uj0(wj0Var, j, j2, j3, j4, j5);
    }

    public static int b(int i, byte[] bArr) {
        return ((bArr[i] & 255) << 24) | ((bArr[i + 1] & 255) << 16) | ((bArr[i + 2] & 255) << 8) | (bArr[i + 3] & 255);
    }

    public static int c(yd3 yd3Var, long j, e31 e31Var) {
        if (j == yd3Var.d) {
            return 0;
        }
        e31Var.a = j;
        return 1;
    }

    public final int a(yd3 yd3Var, e31 e31Var) {
        boolean z;
        while (true) {
            vj0 vj0Var = this.c;
            vj0Var.getClass();
            long j = vj0Var.f;
            long j2 = vj0Var.g;
            long j3 = vj0Var.h;
            long j4 = j2 - j;
            long j5 = this.d;
            yj0 yj0Var = this.b;
            if (j4 <= j5) {
                this.c = null;
                yj0Var.d();
                return c(yd3Var, j, e31Var);
            }
            long j6 = j3 - yd3Var.d;
            if (j6 < 0 || j6 > 262144) {
                z = false;
            } else {
                yd3Var.l((int) j6, false);
                z = true;
            }
            if (!z) {
                return c(yd3Var, j3, e31Var);
            }
            yd3Var.f = 0;
            xj0 b = yj0Var.b(yd3Var, vj0Var.b);
            int i = b.a;
            long j7 = b.b;
            long j8 = b.c;
            if (i == -3) {
                this.c = null;
                yj0Var.d();
                return c(yd3Var, j3, e31Var);
            }
            if (i == -2) {
                vj0Var.d = j7;
                vj0Var.f = j8;
                vj0Var.h = vj0.a(vj0Var.b, j7, vj0Var.e, j8, vj0Var.g, vj0Var.c);
            } else {
                if (i != -1) {
                    if (i != 0) {
                        vrb.b("Invalid case");
                        return 0;
                    }
                    long j9 = j8 - yd3Var.d;
                    if (j9 >= 0 && j9 <= 262144) {
                        yd3Var.l((int) j9, false);
                    }
                    this.c = null;
                    yj0Var.d();
                    return c(yd3Var, j8, e31Var);
                }
                vj0Var.e = j7;
                vj0Var.g = j8;
                vj0Var.h = vj0.a(vj0Var.b, vj0Var.d, j7, vj0Var.f, j8, vj0Var.c);
            }
        }
    }

    public final void d(long j) {
        vj0 vj0Var = this.c;
        if (vj0Var == null || vj0Var.a != j) {
            uj0 uj0Var = this.a;
            this.c = new vj0(j, uj0Var.a.d(j), uj0Var.c, uj0Var.d, uj0Var.e, uj0Var.f);
        }
    }
}
