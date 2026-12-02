// default package

import j$.util.Objects;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class bg9 {
    public final sh0 a;
    public final int b;
    public final sh0 c;
    public byte d = 0;
    public boolean e = false;
    public boolean f = false;

    public bg9(sh0 sh0Var, sh0 sh0Var2, int i) {
        this.a = sh0Var;
        this.b = i;
        this.c = sh0Var2;
    }

    public static void b(sh0 sh0Var) {
        byte b = sh0Var.n;
        if (b == 2) {
            w2f.p(b == 2);
            sh0Var.n = (byte) 1;
            sh0Var.x();
        }
    }

    public static boolean k(sh0 sh0Var) {
        return sh0Var.n != 0;
    }

    public static void o(sh0 sh0Var, long j) {
        sh0Var.E = true;
        if (sh0Var instanceof urb) {
            urb urbVar = (urb) sh0Var;
            w2f.p(urbVar.E);
            urbVar.c0 = j;
        }
    }

    public final void a(sh0 sh0Var, ee3 ee3Var) {
        w2f.p(this.a == sh0Var || this.c == sh0Var);
        if (k(sh0Var)) {
            if (sh0Var == ((sh0) ee3Var.e)) {
                ee3Var.f = null;
                ee3Var.e = null;
                ee3Var.a = true;
            }
            b(sh0Var);
            w2f.p(sh0Var.n == 1);
            sh0Var.c.i();
            sh0Var.n = (byte) 0;
            sh0Var.r = null;
            sh0Var.s = null;
            sh0Var.E = false;
            sh0Var.q();
            sh0Var.H = null;
            sh0Var.I = -9223372036854775807L;
        }
    }

    public final int c() {
        boolean k = k(this.a);
        sh0 sh0Var = this.c;
        return (k ? 1 : 0) + ((sh0Var == null || !k(sh0Var)) ? 0 : 1);
    }

    public final sh0 d(vx6 vx6Var) {
        ky9 ky9Var;
        if (vx6Var == null || (ky9Var = vx6Var.c[this.b]) == null) {
            return null;
        }
        sh0 sh0Var = this.a;
        if (sh0Var.r == ky9Var) {
            return sh0Var;
        }
        sh0 sh0Var2 = this.c;
        if (sh0Var2 == null || sh0Var2.r != ky9Var) {
            return null;
        }
        return sh0Var2;
    }

    public final boolean e(vx6 vx6Var, sh0 sh0Var) {
        if (sh0Var == null) {
            return true;
        }
        ky9[] ky9VarArr = vx6Var.c;
        int i = this.b;
        ky9 ky9Var = ky9VarArr[i];
        ky9 ky9Var2 = sh0Var.r;
        if (ky9Var2 == null) {
            return true;
        }
        if (ky9Var2 == ky9Var) {
            if (ky9Var == null || sh0Var.m()) {
                return true;
            }
            vx6 vx6Var2 = vx6Var.m;
            if (vx6Var.g.f && vx6Var2 != null && vx6Var2.e && ((sh0Var instanceof urb) || (sh0Var instanceof fk7) || sh0Var.y >= vx6Var2.e())) {
                return true;
            }
        }
        do {
            vx6Var = vx6Var.m;
            if (vx6Var == null) {
                return false;
            }
        } while (!Objects.equals(vx6Var.c[i], sh0Var.r));
        return true;
    }

    public final boolean f() {
        sh0 sh0Var = this.a;
        boolean n = k(sh0Var) ? sh0Var.n() : true;
        sh0 sh0Var2 = this.c;
        return (sh0Var2 == null || sh0Var2.n == 0) ? n : n & sh0Var2.n();
    }

    public final boolean g() {
        byte b = this.d;
        return b == 2 || b == 5 || b == 3 || b == 4;
    }

    public final boolean h(vx6 vx6Var) {
        byte b = this.d;
        boolean z = (b == 2 || b == 5) && d(vx6Var) == this.a;
        byte b2 = this.d;
        return z || ((b2 == 3 || b2 == 4) && d(vx6Var) == this.c);
    }

    public final boolean i(vx6 vx6Var) {
        return d(vx6Var) != null;
    }

    public final boolean j() {
        byte b = this.d;
        if (b == 0 || b == 2 || b == 5) {
            return k(this.a);
        }
        sh0 sh0Var = this.c;
        sh0Var.getClass();
        return sh0Var.n != 0;
    }

    public final void l(boolean z) {
        if (z) {
            if (this.e) {
                sh0 sh0Var = this.a;
                w2f.p(sh0Var.n == 0);
                sh0Var.c.i();
                sh0Var.v();
                this.e = false;
                return;
            }
            return;
        }
        if (this.f) {
            sh0 sh0Var2 = this.c;
            sh0Var2.getClass();
            w2f.p(sh0Var2.n == 0);
            sh0Var2.c.i();
            sh0Var2.v();
            this.f = false;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int m(sh0 sh0Var, vx6 vx6Var, b8c b8cVar, ee3 ee3Var) {
        sh0 sh0Var2;
        byte b;
        byte b2;
        ky9[] ky9VarArr = vx6Var.c;
        if (sh0Var == null || sh0Var.n == 0 || (sh0Var == (sh0Var2 = this.a) && ((b2 = this.d) == 2 || b2 == 5))) {
            return 1;
        }
        if (sh0Var == this.c && ((b = this.d) == 3 || b == 4)) {
            return 1;
        }
        ky9 ky9Var = sh0Var.r;
        int i = this.b;
        Object[] objArr = ky9Var != ky9VarArr[i];
        boolean q = b8cVar.q(i);
        if (!q || objArr != false) {
            if (!sh0Var.E) {
                f94 f94Var = ((f94[]) b8cVar.d)[i];
                int length = f94Var != null ? f94Var.length() : 0;
                dr4[] dr4VarArr = new dr4[length];
                for (int i2 = 0; i2 < length; i2++) {
                    f94Var.getClass();
                    dr4VarArr[i2] = f94Var.i(i2);
                }
                ky9 ky9Var2 = ky9VarArr[i];
                ky9Var2.getClass();
                sh0Var.C(dr4VarArr, ky9Var2, vx6Var.e(), vx6Var.p, vx6Var.g.a);
                return 3;
            }
            if (!sh0Var.n()) {
                return 0;
            }
            a(sh0Var, ee3Var);
            if (!q || g()) {
                l(sh0Var == sh0Var2);
                return 1;
            }
        }
        return 1;
    }

    public final void n() {
        if (!k(this.a)) {
            l(true);
        }
        sh0 sh0Var = this.c;
        if (sh0Var == null || sh0Var.n != 0) {
            return;
        }
        l(false);
    }

    public final void p() {
        byte b;
        sh0 sh0Var = this.a;
        byte b2 = sh0Var.n;
        if (b2 == 1 && this.d != 5) {
            w2f.p(b2 == 1);
            sh0Var.n = (byte) 2;
            sh0Var.w();
            return;
        }
        sh0 sh0Var2 = this.c;
        if (sh0Var2 == null || (b = sh0Var2.n) != 1 || this.d == 4) {
            return;
        }
        w2f.p(b == 1);
        sh0Var2.n = (byte) 2;
        sh0Var2.w();
    }
}
