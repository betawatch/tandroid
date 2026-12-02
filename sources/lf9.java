// default package

import j$.util.Objects;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class lf9 {
    public final fh0 a;
    public final int b;
    public final fh0 c;
    public byte d = 0;
    public boolean e = false;
    public boolean f = false;

    public lf9(fh0 fh0Var, fh0 fh0Var2, int i) {
        this.a = fh0Var;
        this.b = i;
        this.c = fh0Var2;
    }

    public static void b(fh0 fh0Var) {
        byte b = fh0Var.n;
        if (b == 2) {
            y1f.p(b == 2);
            fh0Var.n = (byte) 1;
            fh0Var.x();
        }
    }

    public static boolean k(fh0 fh0Var) {
        return fh0Var.n != 0;
    }

    public static void o(fh0 fh0Var, long j) {
        fh0Var.E = true;
        if (fh0Var instanceof brb) {
            brb brbVar = (brb) fh0Var;
            y1f.p(brbVar.E);
            brbVar.c0 = j;
        }
    }

    public final void a(fh0 fh0Var, ld3 ld3Var) {
        y1f.p(this.a == fh0Var || this.c == fh0Var);
        if (k(fh0Var)) {
            if (fh0Var == ((fh0) ld3Var.e)) {
                ld3Var.f = null;
                ld3Var.e = null;
                ld3Var.a = true;
            }
            b(fh0Var);
            y1f.p(fh0Var.n == 1);
            fh0Var.c.g();
            fh0Var.n = (byte) 0;
            fh0Var.r = null;
            fh0Var.s = null;
            fh0Var.E = false;
            fh0Var.q();
            fh0Var.H = null;
            fh0Var.I = -9223372036854775807L;
        }
    }

    public final int c() {
        boolean k = k(this.a);
        fh0 fh0Var = this.c;
        return (k ? 1 : 0) + ((fh0Var == null || !k(fh0Var)) ? 0 : 1);
    }

    public final fh0 d(cx6 cx6Var) {
        ux9 ux9Var;
        if (cx6Var == null || (ux9Var = cx6Var.c[this.b]) == null) {
            return null;
        }
        fh0 fh0Var = this.a;
        if (fh0Var.r == ux9Var) {
            return fh0Var;
        }
        fh0 fh0Var2 = this.c;
        if (fh0Var2 == null || fh0Var2.r != ux9Var) {
            return null;
        }
        return fh0Var2;
    }

    public final boolean e(cx6 cx6Var, fh0 fh0Var) {
        if (fh0Var == null) {
            return true;
        }
        ux9[] ux9VarArr = cx6Var.c;
        int i = this.b;
        ux9 ux9Var = ux9VarArr[i];
        ux9 ux9Var2 = fh0Var.r;
        if (ux9Var2 == null) {
            return true;
        }
        if (ux9Var2 == ux9Var) {
            if (ux9Var == null || fh0Var.m()) {
                return true;
            }
            cx6 cx6Var2 = cx6Var.m;
            if (cx6Var.g.f && cx6Var2 != null && cx6Var2.e && ((fh0Var instanceof brb) || (fh0Var instanceof lj7) || fh0Var.y >= cx6Var2.e())) {
                return true;
            }
        }
        do {
            cx6Var = cx6Var.m;
            if (cx6Var == null) {
                return false;
            }
        } while (!Objects.equals(cx6Var.c[i], fh0Var.r));
        return true;
    }

    public final boolean f() {
        fh0 fh0Var = this.a;
        boolean n = k(fh0Var) ? fh0Var.n() : true;
        fh0 fh0Var2 = this.c;
        return (fh0Var2 == null || fh0Var2.n == 0) ? n : n & fh0Var2.n();
    }

    public final boolean g() {
        byte b = this.d;
        return b == 2 || b == 5 || b == 3 || b == 4;
    }

    public final boolean h(cx6 cx6Var) {
        byte b = this.d;
        boolean z = (b == 2 || b == 5) && d(cx6Var) == this.a;
        byte b2 = this.d;
        return z || ((b2 == 3 || b2 == 4) && d(cx6Var) == this.c);
    }

    public final boolean i(cx6 cx6Var) {
        return d(cx6Var) != null;
    }

    public final boolean j() {
        byte b = this.d;
        if (b == 0 || b == 2 || b == 5) {
            return k(this.a);
        }
        fh0 fh0Var = this.c;
        fh0Var.getClass();
        return fh0Var.n != 0;
    }

    public final void l(boolean z) {
        if (z) {
            if (this.e) {
                fh0 fh0Var = this.a;
                y1f.p(fh0Var.n == 0);
                fh0Var.c.g();
                fh0Var.v();
                this.e = false;
                return;
            }
            return;
        }
        if (this.f) {
            fh0 fh0Var2 = this.c;
            fh0Var2.getClass();
            y1f.p(fh0Var2.n == 0);
            fh0Var2.c.g();
            fh0Var2.v();
            this.f = false;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int m(fh0 fh0Var, cx6 cx6Var, i7c i7cVar, ld3 ld3Var) {
        fh0 fh0Var2;
        byte b;
        byte b2;
        ux9[] ux9VarArr = cx6Var.c;
        if (fh0Var == null || fh0Var.n == 0 || (fh0Var == (fh0Var2 = this.a) && ((b2 = this.d) == 2 || b2 == 5))) {
            return 1;
        }
        if (fh0Var == this.c && ((b = this.d) == 3 || b == 4)) {
            return 1;
        }
        ux9 ux9Var = fh0Var.r;
        int i = this.b;
        Object[] objArr = ux9Var != ux9VarArr[i];
        boolean q = i7cVar.q(i);
        if (!q || objArr != false) {
            if (!fh0Var.E) {
                k84 k84Var = ((k84[]) i7cVar.d)[i];
                int length = k84Var != null ? k84Var.length() : 0;
                jq4[] jq4VarArr = new jq4[length];
                for (int i2 = 0; i2 < length; i2++) {
                    k84Var.getClass();
                    jq4VarArr[i2] = k84Var.i(i2);
                }
                ux9 ux9Var2 = ux9VarArr[i];
                ux9Var2.getClass();
                fh0Var.C(jq4VarArr, ux9Var2, cx6Var.e(), cx6Var.p, cx6Var.g.a);
                return 3;
            }
            if (!fh0Var.n()) {
                return 0;
            }
            a(fh0Var, ld3Var);
            if (!q || g()) {
                l(fh0Var == fh0Var2);
                return 1;
            }
        }
        return 1;
    }

    public final void n() {
        if (!k(this.a)) {
            l(true);
        }
        fh0 fh0Var = this.c;
        if (fh0Var == null || fh0Var.n != 0) {
            return;
        }
        l(false);
    }

    public final void p() {
        byte b;
        fh0 fh0Var = this.a;
        byte b2 = fh0Var.n;
        if (b2 == 1 && this.d != 5) {
            y1f.p(b2 == 1);
            fh0Var.n = (byte) 2;
            fh0Var.w();
            return;
        }
        fh0 fh0Var2 = this.c;
        if (fh0Var2 == null || (b = fh0Var2.n) != 1 || this.d == 4) {
            return;
        }
        y1f.p(b == 1);
        fh0Var2.n = (byte) 2;
        fh0Var2.w();
    }
}
