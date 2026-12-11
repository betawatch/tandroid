// default package

import j$.util.Objects;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class li9 {
    public final ei0 a;
    public final int b;
    public final ei0 c;
    public byte d = 0;
    public boolean e = false;
    public boolean f = false;

    public li9(ei0 ei0Var, ei0 ei0Var2, int i) {
        this.a = ei0Var;
        this.b = i;
        this.c = ei0Var2;
    }

    public static void b(ei0 ei0Var) {
        byte b = ei0Var.n;
        if (b == 2) {
            g5f.p(b == 2);
            ei0Var.n = (byte) 1;
            ei0Var.x();
        }
    }

    public static boolean k(ei0 ei0Var) {
        return ei0Var.n != 0;
    }

    public static void o(ei0 ei0Var, long j) {
        ei0Var.E = true;
        if (ei0Var instanceof fub) {
            fub fubVar = (fub) ei0Var;
            g5f.p(fubVar.E);
            fubVar.c0 = j;
        }
    }

    public final void a(ei0 ei0Var, ne3 ne3Var) {
        g5f.p(this.a == ei0Var || this.c == ei0Var);
        if (k(ei0Var)) {
            if (ei0Var == ((ei0) ne3Var.e)) {
                ne3Var.f = null;
                ne3Var.e = null;
                ne3Var.a = true;
            }
            b(ei0Var);
            g5f.p(ei0Var.n == 1);
            ei0Var.c.b();
            ei0Var.n = (byte) 0;
            ei0Var.r = null;
            ei0Var.s = null;
            ei0Var.E = false;
            ei0Var.q();
            ei0Var.H = null;
            ei0Var.I = -9223372036854775807L;
        }
    }

    public final int c() {
        boolean k = k(this.a);
        ei0 ei0Var = this.c;
        return (k ? 1 : 0) + ((ei0Var == null || !k(ei0Var)) ? 0 : 1);
    }

    public final ei0 d(fz6 fz6Var) {
        o0a o0aVar;
        if (fz6Var == null || (o0aVar = fz6Var.c[this.b]) == null) {
            return null;
        }
        ei0 ei0Var = this.a;
        if (ei0Var.r == o0aVar) {
            return ei0Var;
        }
        ei0 ei0Var2 = this.c;
        if (ei0Var2 == null || ei0Var2.r != o0aVar) {
            return null;
        }
        return ei0Var2;
    }

    public final boolean e(fz6 fz6Var, ei0 ei0Var) {
        if (ei0Var == null) {
            return true;
        }
        o0a[] o0aVarArr = fz6Var.c;
        int i = this.b;
        o0a o0aVar = o0aVarArr[i];
        o0a o0aVar2 = ei0Var.r;
        if (o0aVar2 == null) {
            return true;
        }
        if (o0aVar2 == o0aVar) {
            if (o0aVar == null || ei0Var.m()) {
                return true;
            }
            fz6 fz6Var2 = fz6Var.m;
            if (fz6Var.g.f && fz6Var2 != null && fz6Var2.e && ((ei0Var instanceof fub) || (ei0Var instanceof pl7) || ei0Var.y >= fz6Var2.e())) {
                return true;
            }
        }
        do {
            fz6Var = fz6Var.m;
            if (fz6Var == null) {
                return false;
            }
        } while (!Objects.equals(fz6Var.c[i], ei0Var.r));
        return true;
    }

    public final boolean f() {
        ei0 ei0Var = this.a;
        boolean n = k(ei0Var) ? ei0Var.n() : true;
        ei0 ei0Var2 = this.c;
        return (ei0Var2 == null || ei0Var2.n == 0) ? n : n & ei0Var2.n();
    }

    public final boolean g() {
        byte b = this.d;
        return b == 2 || b == 5 || b == 3 || b == 4;
    }

    public final boolean h(fz6 fz6Var) {
        byte b = this.d;
        boolean z = (b == 2 || b == 5) && d(fz6Var) == this.a;
        byte b2 = this.d;
        return z || ((b2 == 3 || b2 == 4) && d(fz6Var) == this.c);
    }

    public final boolean i(fz6 fz6Var) {
        return d(fz6Var) != null;
    }

    public final boolean j() {
        byte b = this.d;
        if (b == 0 || b == 2 || b == 5) {
            return k(this.a);
        }
        ei0 ei0Var = this.c;
        ei0Var.getClass();
        return ei0Var.n != 0;
    }

    public final void l(boolean z) {
        if (z) {
            if (this.e) {
                ei0 ei0Var = this.a;
                g5f.p(ei0Var.n == 0);
                ei0Var.c.b();
                ei0Var.v();
                this.e = false;
                return;
            }
            return;
        }
        if (this.f) {
            ei0 ei0Var2 = this.c;
            ei0Var2.getClass();
            g5f.p(ei0Var2.n == 0);
            ei0Var2.c.b();
            ei0Var2.v();
            this.f = false;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int m(ei0 ei0Var, fz6 fz6Var, jac jacVar, ne3 ne3Var) {
        ei0 ei0Var2;
        byte b;
        byte b2;
        o0a[] o0aVarArr = fz6Var.c;
        if (ei0Var == null || ei0Var.n == 0 || (ei0Var == (ei0Var2 = this.a) && ((b2 = this.d) == 2 || b2 == 5))) {
            return 1;
        }
        if (ei0Var == this.c && ((b = this.d) == 3 || b == 4)) {
            return 1;
        }
        o0a o0aVar = ei0Var.r;
        int i = this.b;
        Object[] objArr = o0aVar != o0aVarArr[i];
        boolean q = jacVar.q(i);
        if (!q || objArr != false) {
            if (!ei0Var.E) {
                m94 m94Var = ((m94[]) jacVar.d)[i];
                int length = m94Var != null ? m94Var.length() : 0;
                sr4[] sr4VarArr = new sr4[length];
                for (int i2 = 0; i2 < length; i2++) {
                    m94Var.getClass();
                    sr4VarArr[i2] = m94Var.i(i2);
                }
                o0a o0aVar2 = o0aVarArr[i];
                o0aVar2.getClass();
                ei0Var.C(sr4VarArr, o0aVar2, fz6Var.e(), fz6Var.p, fz6Var.g.a);
                return 3;
            }
            if (!ei0Var.n()) {
                return 0;
            }
            a(ei0Var, ne3Var);
            if (!q || g()) {
                l(ei0Var == ei0Var2);
                return 1;
            }
        }
        return 1;
    }

    public final void n() {
        if (!k(this.a)) {
            l(true);
        }
        ei0 ei0Var = this.c;
        if (ei0Var == null || ei0Var.n != 0) {
            return;
        }
        l(false);
    }

    public final void p() {
        byte b;
        ei0 ei0Var = this.a;
        byte b2 = ei0Var.n;
        if (b2 == 1 && this.d != 5) {
            g5f.p(b2 == 1);
            ei0Var.n = (byte) 2;
            ei0Var.w();
            return;
        }
        ei0 ei0Var2 = this.c;
        if (ei0Var2 == null || (b = ei0Var2.n) != 1 || this.d == 4) {
            return;
        }
        g5f.p(b == 1);
        ei0Var2.n = (byte) 2;
        ei0Var2.w();
    }
}
