// default package

import j$.util.Objects;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class ui9 {
    public final di0 a;
    public final int b;
    public final di0 c;
    public byte d = 0;
    public boolean e = false;
    public boolean f = false;

    public ui9(di0 di0Var, di0 di0Var2, int i) {
        this.a = di0Var;
        this.b = i;
        this.c = di0Var2;
    }

    public static void b(di0 di0Var) {
        byte b = di0Var.n;
        if (b == 2) {
            p5f.p(b == 2);
            di0Var.n = (byte) 1;
            di0Var.x();
        }
    }

    public static boolean k(di0 di0Var) {
        return di0Var.n != 0;
    }

    public static void o(di0 di0Var, long j) {
        di0Var.E = true;
        if (di0Var instanceof kub) {
            kub kubVar = (kub) di0Var;
            p5f.p(kubVar.E);
            kubVar.c0 = j;
        }
    }

    public final void a(di0 di0Var, pe3 pe3Var) {
        p5f.p(this.a == di0Var || this.c == di0Var);
        if (k(di0Var)) {
            if (di0Var == ((di0) pe3Var.e)) {
                pe3Var.f = null;
                pe3Var.e = null;
                pe3Var.a = true;
            }
            b(di0Var);
            p5f.p(di0Var.n == 1);
            di0Var.c.b();
            di0Var.n = (byte) 0;
            di0Var.r = null;
            di0Var.s = null;
            di0Var.E = false;
            di0Var.q();
            di0Var.H = null;
            di0Var.I = -9223372036854775807L;
        }
    }

    public final int c() {
        boolean k = k(this.a);
        di0 di0Var = this.c;
        return (k ? 1 : 0) + ((di0Var == null || !k(di0Var)) ? 0 : 1);
    }

    public final di0 d(rz6 rz6Var) {
        x0a x0aVar;
        if (rz6Var == null || (x0aVar = rz6Var.c[this.b]) == null) {
            return null;
        }
        di0 di0Var = this.a;
        if (di0Var.r == x0aVar) {
            return di0Var;
        }
        di0 di0Var2 = this.c;
        if (di0Var2 == null || di0Var2.r != x0aVar) {
            return null;
        }
        return di0Var2;
    }

    public final boolean e(rz6 rz6Var, di0 di0Var) {
        if (di0Var == null) {
            return true;
        }
        x0a[] x0aVarArr = rz6Var.c;
        int i = this.b;
        x0a x0aVar = x0aVarArr[i];
        x0a x0aVar2 = di0Var.r;
        if (x0aVar2 == null) {
            return true;
        }
        if (x0aVar2 == x0aVar) {
            if (x0aVar == null || di0Var.m()) {
                return true;
            }
            rz6 rz6Var2 = rz6Var.m;
            if (rz6Var.g.f && rz6Var2 != null && rz6Var2.e && ((di0Var instanceof kub) || (di0Var instanceof cm7) || di0Var.y >= rz6Var2.e())) {
                return true;
            }
        }
        do {
            rz6Var = rz6Var.m;
            if (rz6Var == null) {
                return false;
            }
        } while (!Objects.equals(rz6Var.c[i], di0Var.r));
        return true;
    }

    public final boolean f() {
        di0 di0Var = this.a;
        boolean n = k(di0Var) ? di0Var.n() : true;
        di0 di0Var2 = this.c;
        return (di0Var2 == null || di0Var2.n == 0) ? n : n & di0Var2.n();
    }

    public final boolean g() {
        byte b = this.d;
        return b == 2 || b == 5 || b == 3 || b == 4;
    }

    public final boolean h(rz6 rz6Var) {
        byte b = this.d;
        boolean z = (b == 2 || b == 5) && d(rz6Var) == this.a;
        byte b2 = this.d;
        return z || ((b2 == 3 || b2 == 4) && d(rz6Var) == this.c);
    }

    public final boolean i(rz6 rz6Var) {
        return d(rz6Var) != null;
    }

    public final boolean j() {
        byte b = this.d;
        if (b == 0 || b == 2 || b == 5) {
            return k(this.a);
        }
        di0 di0Var = this.c;
        di0Var.getClass();
        return di0Var.n != 0;
    }

    public final void l(boolean z) {
        if (z) {
            if (this.e) {
                di0 di0Var = this.a;
                p5f.p(di0Var.n == 0);
                di0Var.c.b();
                di0Var.v();
                this.e = false;
                return;
            }
            return;
        }
        if (this.f) {
            di0 di0Var2 = this.c;
            di0Var2.getClass();
            p5f.p(di0Var2.n == 0);
            di0Var2.c.b();
            di0Var2.v();
            this.f = false;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int m(di0 di0Var, rz6 rz6Var, pac pacVar, pe3 pe3Var) {
        di0 di0Var2;
        byte b;
        byte b2;
        x0a[] x0aVarArr = rz6Var.c;
        if (di0Var == null || di0Var.n == 0 || (di0Var == (di0Var2 = this.a) && ((b2 = this.d) == 2 || b2 == 5))) {
            return 1;
        }
        if (di0Var == this.c && ((b = this.d) == 3 || b == 4)) {
            return 1;
        }
        x0a x0aVar = di0Var.r;
        int i = this.b;
        Object[] objArr = x0aVar != x0aVarArr[i];
        boolean q = pacVar.q(i);
        if (!q || objArr != false) {
            if (!di0Var.E) {
                n94 n94Var = ((n94[]) pacVar.d)[i];
                int length = n94Var != null ? n94Var.length() : 0;
                ur4[] ur4VarArr = new ur4[length];
                for (int i2 = 0; i2 < length; i2++) {
                    n94Var.getClass();
                    ur4VarArr[i2] = n94Var.i(i2);
                }
                x0a x0aVar2 = x0aVarArr[i];
                x0aVar2.getClass();
                di0Var.C(ur4VarArr, x0aVar2, rz6Var.e(), rz6Var.p, rz6Var.g.a);
                return 3;
            }
            if (!di0Var.n()) {
                return 0;
            }
            a(di0Var, pe3Var);
            if (!q || g()) {
                l(di0Var == di0Var2);
                return 1;
            }
        }
        return 1;
    }

    public final void n() {
        if (!k(this.a)) {
            l(true);
        }
        di0 di0Var = this.c;
        if (di0Var == null || di0Var.n != 0) {
            return;
        }
        l(false);
    }

    public final void p() {
        byte b;
        di0 di0Var = this.a;
        byte b2 = di0Var.n;
        if (b2 == 1 && this.d != 5) {
            p5f.p(b2 == 1);
            di0Var.n = (byte) 2;
            di0Var.w();
            return;
        }
        di0 di0Var2 = this.c;
        if (di0Var2 == null || (b = di0Var2.n) != 1 || this.d == 4) {
            return;
        }
        p5f.p(b == 1);
        di0Var2.n = (byte) 2;
        di0Var2.w();
    }
}
