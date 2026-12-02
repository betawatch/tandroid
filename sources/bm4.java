// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class bm4 {
    public final vi0 a;
    public final zi0 b;
    public wi0 c;
    public final int d;

    public bm4(xi0 xi0Var, zi0 zi0Var, long j, long j2, long j3, long j4, long j5, int i) {
        this.b = zi0Var;
        this.d = i;
        this.a = new vi0(xi0Var, j, j2, j3, j4, j5);
    }

    public static int b(int i, byte[] bArr) {
        return ((bArr[i] & 255) << 24) | ((bArr[i + 1] & 255) << 16) | ((bArr[i + 2] & 255) << 8) | (bArr[i + 3] & 255);
    }

    public static int c(ic3 ic3Var, long j, h21 h21Var) {
        if (j == ic3Var.d) {
            return 0;
        }
        h21Var.a = j;
        return 1;
    }

    public final int a(ic3 ic3Var, h21 h21Var) {
        boolean z;
        while (true) {
            wi0 wi0Var = this.c;
            wi0Var.getClass();
            long j = wi0Var.f;
            long j2 = wi0Var.g;
            long j3 = wi0Var.h;
            long j4 = j2 - j;
            long j5 = this.d;
            zi0 zi0Var = this.b;
            if (j4 <= j5) {
                this.c = null;
                zi0Var.c();
                return c(ic3Var, j, h21Var);
            }
            long j6 = j3 - ic3Var.d;
            if (j6 < 0 || j6 > 262144) {
                z = false;
            } else {
                ic3Var.l((int) j6, false);
                z = true;
            }
            if (!z) {
                return c(ic3Var, j3, h21Var);
            }
            ic3Var.f = 0;
            yi0 b = zi0Var.b(ic3Var, wi0Var.b);
            int i = b.a;
            long j7 = b.b;
            long j8 = b.c;
            if (i == -3) {
                this.c = null;
                zi0Var.c();
                return c(ic3Var, j3, h21Var);
            }
            if (i == -2) {
                wi0Var.d = j7;
                wi0Var.f = j8;
                wi0Var.h = wi0.a(wi0Var.b, j7, wi0Var.e, j8, wi0Var.g, wi0Var.c);
            } else {
                if (i != -1) {
                    if (i != 0) {
                        rmb.g("Invalid case");
                        return 0;
                    }
                    long j9 = j8 - ic3Var.d;
                    if (j9 >= 0 && j9 <= 262144) {
                        ic3Var.l((int) j9, false);
                    }
                    this.c = null;
                    zi0Var.c();
                    return c(ic3Var, j8, h21Var);
                }
                wi0Var.e = j7;
                wi0Var.g = j8;
                wi0Var.h = wi0.a(wi0Var.b, wi0Var.d, j7, wi0Var.f, j8, wi0Var.c);
            }
        }
    }

    public final void d(long j) {
        wi0 wi0Var = this.c;
        if (wi0Var == null || wi0Var.a != j) {
            vi0 vi0Var = this.a;
            this.c = new wi0(j, vi0Var.a.d(j), vi0Var.c, vi0Var.d, vi0Var.e, vi0Var.f);
        }
    }
}
