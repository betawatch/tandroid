// default package

import j$.util.Objects;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class bs9 {
    public final nj0 a;
    public final int b;
    public final nj0 c;
    public byte d = 0;
    public boolean e = false;
    public boolean f = false;

    public bs9(nj0 nj0Var, nj0 nj0Var2, int i) {
        this.a = nj0Var;
        this.b = i;
        this.c = nj0Var2;
    }

    public static void b(nj0 nj0Var) {
        byte b = nj0Var.n;
        if (b == 2) {
            i4h.q(b == 2);
            nj0Var.n = (byte) 1;
            nj0Var.x();
        }
    }

    public static boolean k(nj0 nj0Var) {
        return nj0Var.n != 0;
    }

    public static void o(nj0 nj0Var, long j) {
        nj0Var.H = true;
        if (nj0Var instanceof lpd) {
            lpd lpdVar = (lpd) nj0Var;
            i4h.q(lpdVar.H);
            lpdVar.f0 = j;
        }
    }

    public final void a(nj0 nj0Var, rh3 rh3Var) {
        i4h.q(this.a == nj0Var || this.c == nj0Var);
        if (k(nj0Var)) {
            if (nj0Var == ((nj0) rh3Var.e)) {
                rh3Var.f = null;
                rh3Var.e = null;
                rh3Var.a = true;
            }
            b(nj0Var);
            i4h.q(nj0Var.n == 1);
            nj0Var.c.k();
            nj0Var.n = (byte) 0;
            nj0Var.r = null;
            nj0Var.s = null;
            nj0Var.H = false;
            nj0Var.p();
            nj0Var.K = null;
            nj0Var.L = -9223372036854775807L;
        }
    }

    public final int c() {
        boolean k = k(this.a);
        nj0 nj0Var = this.c;
        return (k ? 1 : 0) + ((nj0Var == null || !k(nj0Var)) ? 0 : 1);
    }

    public final nj0 d(d77 d77Var) {
        uaa uaaVar;
        if (d77Var == null || (uaaVar = d77Var.c[this.b]) == null) {
            return null;
        }
        nj0 nj0Var = this.a;
        if (nj0Var.r == uaaVar) {
            return nj0Var;
        }
        nj0 nj0Var2 = this.c;
        if (nj0Var2 == null || nj0Var2.r != uaaVar) {
            return null;
        }
        return nj0Var2;
    }

    public final boolean e(d77 d77Var, nj0 nj0Var) {
        if (nj0Var == null) {
            return true;
        }
        uaa[] uaaVarArr = d77Var.c;
        int i = this.b;
        uaa uaaVar = uaaVarArr[i];
        uaa uaaVar2 = nj0Var.r;
        if (uaaVar2 == null) {
            return true;
        }
        if (uaaVar2 == uaaVar) {
            if (uaaVar == null || nj0Var.j()) {
                return true;
            }
            d77 d77Var2 = d77Var.m;
            if (d77Var.g.f && d77Var2 != null && d77Var2.e && ((nj0Var instanceof lpd) || (nj0Var instanceof rt7) || nj0Var.y >= d77Var2.e())) {
                return true;
            }
        }
        do {
            d77Var = d77Var.m;
            if (d77Var == null) {
                return false;
            }
        } while (!Objects.equals(d77Var.c[i], nj0Var.r));
        return true;
    }

    public final boolean f() {
        nj0 nj0Var = this.a;
        boolean l = k(nj0Var) ? nj0Var.l() : true;
        nj0 nj0Var2 = this.c;
        return (nj0Var2 == null || nj0Var2.n == 0) ? l : l & nj0Var2.l();
    }

    public final boolean g() {
        byte b = this.d;
        return b == 2 || b == 5 || b == 3 || b == 4;
    }

    public final boolean h(d77 d77Var) {
        byte b = this.d;
        boolean z = (b == 2 || b == 5) && d(d77Var) == this.a;
        byte b2 = this.d;
        return z || ((b2 == 3 || b2 == 4) && d(d77Var) == this.c);
    }

    public final boolean i(d77 d77Var) {
        return d(d77Var) != null;
    }

    public final boolean j() {
        byte b = this.d;
        if (b == 0 || b == 2 || b == 5) {
            return k(this.a);
        }
        nj0 nj0Var = this.c;
        nj0Var.getClass();
        return nj0Var.n != 0;
    }

    public final void l(boolean z) {
        if (z) {
            if (this.e) {
                nj0 nj0Var = this.a;
                i4h.q(nj0Var.n == 0);
                nj0Var.c.k();
                nj0Var.v();
                this.e = false;
                return;
            }
            return;
        }
        if (this.f) {
            nj0 nj0Var2 = this.c;
            nj0Var2.getClass();
            i4h.q(nj0Var2.n == 0);
            nj0Var2.c.k();
            nj0Var2.v();
            this.f = false;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int m(nj0 nj0Var, d77 d77Var, wx6 wx6Var, rh3 rh3Var) {
        nj0 nj0Var2;
        byte b;
        byte b2;
        uaa[] uaaVarArr = d77Var.c;
        if (nj0Var == null || nj0Var.n == 0 || (nj0Var == (nj0Var2 = this.a) && ((b2 = this.d) == 2 || b2 == 5))) {
            return 1;
        }
        if (nj0Var == this.c && ((b = this.d) == 3 || b == 4)) {
            return 1;
        }
        uaa uaaVar = nj0Var.r;
        int i = this.b;
        Object[] objArr = uaaVar != uaaVarArr[i];
        boolean r = wx6Var.r(i);
        if (!r || objArr != false) {
            if (!nj0Var.H) {
                ge4 ge4Var = ((ge4[]) wx6Var.d)[i];
                int length = ge4Var != null ? ge4Var.length() : 0;
                cx4[] cx4VarArr = new cx4[length];
                for (int i2 = 0; i2 < length; i2++) {
                    ge4Var.getClass();
                    cx4VarArr[i2] = ge4Var.i(i2);
                }
                uaa uaaVar2 = uaaVarArr[i];
                uaaVar2.getClass();
                nj0Var.C(cx4VarArr, uaaVar2, d77Var.e(), d77Var.p, d77Var.g.a);
                return 3;
            }
            if (!nj0Var.l()) {
                return 0;
            }
            a(nj0Var, rh3Var);
            if (!r || g()) {
                l(nj0Var == nj0Var2);
                return 1;
            }
        }
        return 1;
    }

    public final void n() {
        if (!k(this.a)) {
            l(true);
        }
        nj0 nj0Var = this.c;
        if (nj0Var == null || nj0Var.n != 0) {
            return;
        }
        l(false);
    }

    public final void p() {
        byte b;
        nj0 nj0Var = this.a;
        byte b2 = nj0Var.n;
        if (b2 == 1 && this.d != 5) {
            i4h.q(b2 == 1);
            nj0Var.n = (byte) 2;
            nj0Var.w();
            return;
        }
        nj0 nj0Var2 = this.c;
        if (nj0Var2 == null || (b = nj0Var2.n) != 1 || this.d == 4) {
            return;
        }
        i4h.q(b == 1);
        nj0Var2.n = (byte) 2;
        nj0Var2.w();
    }
}
