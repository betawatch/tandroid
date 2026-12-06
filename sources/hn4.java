// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class hn4 {
    public final oj0 a;
    public final sj0 b;
    public pj0 c;
    public final int d;

    public hn4(qj0 qj0Var, sj0 sj0Var, long j, long j2, long j3, long j4, long j5, int i) {
        this.b = sj0Var;
        this.d = i;
        this.a = new oj0(qj0Var, j, j2, j3, j4, j5);
    }

    public static int b(int i, byte[] bArr) {
        return ((bArr[i] & 255) << 24) | ((bArr[i + 1] & 255) << 16) | ((bArr[i + 2] & 255) << 8) | (bArr[i + 3] & 255);
    }

    public static int c(hd3 hd3Var, long j, z21 z21Var) {
        if (j == hd3Var.d) {
            return 0;
        }
        z21Var.a = j;
        return 1;
    }

    public final int a(hd3 hd3Var, z21 z21Var) {
        boolean z;
        while (true) {
            pj0 pj0Var = this.c;
            pj0Var.getClass();
            long j = pj0Var.f;
            long j2 = pj0Var.g;
            long j3 = pj0Var.h;
            long j4 = j2 - j;
            long j5 = this.d;
            sj0 sj0Var = this.b;
            if (j4 <= j5) {
                this.c = null;
                sj0Var.c();
                return c(hd3Var, j, z21Var);
            }
            long j6 = j3 - hd3Var.d;
            if (j6 < 0 || j6 > 262144) {
                z = false;
            } else {
                hd3Var.l((int) j6, false);
                z = true;
            }
            if (!z) {
                return c(hd3Var, j3, z21Var);
            }
            hd3Var.f = 0;
            rj0 b = sj0Var.b(hd3Var, pj0Var.b);
            int i = b.a;
            long j7 = b.b;
            long j8 = b.c;
            if (i == -3) {
                this.c = null;
                sj0Var.c();
                return c(hd3Var, j3, z21Var);
            }
            if (i == -2) {
                pj0Var.d = j7;
                pj0Var.f = j8;
                pj0Var.h = pj0.a(pj0Var.b, j7, pj0Var.e, j8, pj0Var.g, pj0Var.c);
            } else {
                if (i != -1) {
                    if (i != 0) {
                        fpb.c("Invalid case");
                        return 0;
                    }
                    long j9 = j8 - hd3Var.d;
                    if (j9 >= 0 && j9 <= 262144) {
                        hd3Var.l((int) j9, false);
                    }
                    this.c = null;
                    sj0Var.c();
                    return c(hd3Var, j8, z21Var);
                }
                pj0Var.e = j7;
                pj0Var.g = j8;
                pj0Var.h = pj0.a(pj0Var.b, pj0Var.d, j7, pj0Var.f, j8, pj0Var.c);
            }
        }
    }

    public final void d(long j) {
        pj0 pj0Var = this.c;
        if (pj0Var == null || pj0Var.a != j) {
            oj0 oj0Var = this.a;
            this.c = new pj0(j, oj0Var.a.c(j), oj0Var.c, oj0Var.d, oj0Var.e, oj0Var.f);
        }
    }
}
