// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class rs4 {
    public final cl0 a;
    public final gl0 b;
    public dl0 c;
    public final int d;

    public rs4(el0 el0Var, gl0 gl0Var, long j, long j2, long j3, long j4, long j5, int i) {
        this.b = gl0Var;
        this.d = i;
        this.a = new cl0(el0Var, j, j2, j3, j4, j5);
    }

    public static int b(int i, byte[] bArr) {
        return ((bArr[i] & 255) << 24) | ((bArr[i + 1] & 255) << 16) | ((bArr[i + 2] & 255) << 8) | (bArr[i + 3] & 255);
    }

    public static int c(pg3 pg3Var, long j, q41 q41Var) {
        if (j == pg3Var.d) {
            return 0;
        }
        q41Var.a = j;
        return 1;
    }

    public final int a(pg3 pg3Var, q41 q41Var) {
        boolean z;
        while (true) {
            dl0 dl0Var = this.c;
            dl0Var.getClass();
            long j = dl0Var.f;
            long j2 = dl0Var.g;
            long j3 = dl0Var.h;
            long j4 = j2 - j;
            long j5 = this.d;
            gl0 gl0Var = this.b;
            if (j4 <= j5) {
                this.c = null;
                gl0Var.c();
                return c(pg3Var, j, q41Var);
            }
            long j6 = j3 - pg3Var.d;
            if (j6 < 0 || j6 > 262144) {
                z = false;
            } else {
                pg3Var.j((int) j6, false);
                z = true;
            }
            if (!z) {
                return c(pg3Var, j3, q41Var);
            }
            pg3Var.f = 0;
            fl0 b = gl0Var.b(pg3Var, dl0Var.b);
            int i = b.a;
            long j7 = b.b;
            long j8 = b.c;
            if (i == -3) {
                this.c = null;
                gl0Var.c();
                return c(pg3Var, j3, q41Var);
            }
            if (i == -2) {
                dl0Var.d = j7;
                dl0Var.f = j8;
                dl0Var.h = dl0.a(dl0Var.b, j7, dl0Var.e, j8, dl0Var.g, dl0Var.c);
            } else {
                if (i != -1) {
                    if (i != 0) {
                        dld.b("Invalid case");
                        return 0;
                    }
                    long j9 = j8 - pg3Var.d;
                    if (j9 >= 0 && j9 <= 262144) {
                        pg3Var.j((int) j9, false);
                    }
                    this.c = null;
                    gl0Var.c();
                    return c(pg3Var, j8, q41Var);
                }
                dl0Var.e = j7;
                dl0Var.g = j8;
                dl0Var.h = dl0.a(dl0Var.b, dl0Var.d, j7, dl0Var.f, j8, dl0Var.c);
            }
        }
    }

    public final void d(long j) {
        dl0 dl0Var = this.c;
        if (dl0Var == null || dl0Var.a != j) {
            cl0 cl0Var = this.a;
            this.c = new dl0(j, cl0Var.a.c(j), cl0Var.c, cl0Var.d, cl0Var.e, cl0Var.f);
        }
    }
}
