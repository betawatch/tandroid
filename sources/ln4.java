// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class ln4 {
    public final tj0 a;
    public final xj0 b;
    public uj0 c;
    public final int d;

    public ln4(vj0 vj0Var, xj0 xj0Var, long j, long j2, long j3, long j4, long j5, int i) {
        this.b = xj0Var;
        this.d = i;
        this.a = new tj0(vj0Var, j, j2, j3, j4, j5);
    }

    public static int b(int i, byte[] bArr) {
        return ((bArr[i] & 255) << 24) | ((bArr[i + 1] & 255) << 16) | ((bArr[i + 2] & 255) << 8) | (bArr[i + 3] & 255);
    }

    public static int c(md3 md3Var, long j, e31 e31Var) {
        if (j == md3Var.d) {
            return 0;
        }
        e31Var.a = j;
        return 1;
    }

    public final int a(md3 md3Var, e31 e31Var) {
        boolean z;
        while (true) {
            uj0 uj0Var = this.c;
            uj0Var.getClass();
            long j = uj0Var.f;
            long j2 = uj0Var.g;
            long j3 = uj0Var.h;
            long j4 = j2 - j;
            long j5 = this.d;
            xj0 xj0Var = this.b;
            if (j4 <= j5) {
                this.c = null;
                xj0Var.c();
                return c(md3Var, j, e31Var);
            }
            long j6 = j3 - md3Var.d;
            if (j6 < 0 || j6 > 262144) {
                z = false;
            } else {
                md3Var.l((int) j6, false);
                z = true;
            }
            if (!z) {
                return c(md3Var, j3, e31Var);
            }
            md3Var.f = 0;
            wj0 b = xj0Var.b(md3Var, uj0Var.b);
            int i = b.a;
            long j7 = b.b;
            long j8 = b.c;
            if (i == -3) {
                this.c = null;
                xj0Var.c();
                return c(md3Var, j3, e31Var);
            }
            if (i == -2) {
                uj0Var.d = j7;
                uj0Var.f = j8;
                uj0Var.h = uj0.a(uj0Var.b, j7, uj0Var.e, j8, uj0Var.g, uj0Var.c);
            } else {
                if (i != -1) {
                    if (i != 0) {
                        bqb.d("Invalid case");
                        return 0;
                    }
                    long j9 = j8 - md3Var.d;
                    if (j9 >= 0 && j9 <= 262144) {
                        md3Var.l((int) j9, false);
                    }
                    this.c = null;
                    xj0Var.c();
                    return c(md3Var, j8, e31Var);
                }
                uj0Var.e = j7;
                uj0Var.g = j8;
                uj0Var.h = uj0.a(uj0Var.b, uj0Var.d, j7, uj0Var.f, j8, uj0Var.c);
            }
        }
    }

    public final void d(long j) {
        uj0 uj0Var = this.c;
        if (uj0Var == null || uj0Var.a != j) {
            tj0 tj0Var = this.a;
            this.c = new uj0(j, tj0Var.a.c(j), tj0Var.c, tj0Var.d, tj0Var.e, tj0Var.f);
        }
    }
}
