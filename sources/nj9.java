// default package

import j$.util.Objects;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class nj9 {
    public final ei0 a;
    public final int b;
    public final ei0 c;
    public byte d = 0;
    public boolean e = false;
    public boolean f = false;

    public nj9(ei0 ei0Var, ei0 ei0Var2, int i) {
        this.a = ei0Var;
        this.b = i;
        this.c = ei0Var2;
    }

    public static void b(ei0 ei0Var) {
        byte b = ei0Var.n;
        if (b == 2) {
            a7f.p(b == 2);
            ei0Var.n = (byte) 1;
            ei0Var.x();
        }
    }

    public static boolean k(ei0 ei0Var) {
        return ei0Var.n != 0;
    }

    public static void o(ei0 ei0Var, long j) {
        ei0Var.E = true;
        if (ei0Var instanceof tvb) {
            tvb tvbVar = (tvb) ei0Var;
            a7f.p(tvbVar.E);
            tvbVar.c0 = j;
        }
    }

    public final void a(ei0 ei0Var, bf3 bf3Var) {
        a7f.p(this.a == ei0Var || this.c == ei0Var);
        if (k(ei0Var)) {
            if (ei0Var == ((ei0) bf3Var.e)) {
                bf3Var.f = null;
                bf3Var.e = null;
                bf3Var.a = true;
            }
            b(ei0Var);
            a7f.p(ei0Var.n == 1);
            ei0Var.c.c();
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

    public final ei0 d(a07 a07Var) {
        u1a u1aVar;
        if (a07Var == null || (u1aVar = a07Var.c[this.b]) == null) {
            return null;
        }
        ei0 ei0Var = this.a;
        if (ei0Var.r == u1aVar) {
            return ei0Var;
        }
        ei0 ei0Var2 = this.c;
        if (ei0Var2 == null || ei0Var2.r != u1aVar) {
            return null;
        }
        return ei0Var2;
    }

    public final boolean e(a07 a07Var, ei0 ei0Var) {
        if (ei0Var == null) {
            return true;
        }
        u1a[] u1aVarArr = a07Var.c;
        int i = this.b;
        u1a u1aVar = u1aVarArr[i];
        u1a u1aVar2 = ei0Var.r;
        if (u1aVar2 == null) {
            return true;
        }
        if (u1aVar2 == u1aVar) {
            if (u1aVar == null || ei0Var.m()) {
                return true;
            }
            a07 a07Var2 = a07Var.m;
            if (a07Var.g.f && a07Var2 != null && a07Var2.e && ((ei0Var instanceof tvb) || (ei0Var instanceof mm7) || ei0Var.y >= a07Var2.e())) {
                return true;
            }
        }
        do {
            a07Var = a07Var.m;
            if (a07Var == null) {
                return false;
            }
        } while (!Objects.equals(a07Var.c[i], ei0Var.r));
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

    public final boolean h(a07 a07Var) {
        byte b = this.d;
        boolean z = (b == 2 || b == 5) && d(a07Var) == this.a;
        byte b2 = this.d;
        return z || ((b2 == 3 || b2 == 4) && d(a07Var) == this.c);
    }

    public final boolean i(a07 a07Var) {
        return d(a07Var) != null;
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
                a7f.p(ei0Var.n == 0);
                ei0Var.c.c();
                ei0Var.v();
                this.e = false;
                return;
            }
            return;
        }
        if (this.f) {
            ei0 ei0Var2 = this.c;
            ei0Var2.getClass();
            a7f.p(ei0Var2.n == 0);
            ei0Var2.c.c();
            ei0Var2.v();
            this.f = false;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int m(ei0 ei0Var, a07 a07Var, ccc cccVar, bf3 bf3Var) {
        ei0 ei0Var2;
        byte b;
        byte b2;
        u1a[] u1aVarArr = a07Var.c;
        if (ei0Var == null || ei0Var.n == 0 || (ei0Var == (ei0Var2 = this.a) && ((b2 = this.d) == 2 || b2 == 5))) {
            return 1;
        }
        if (ei0Var == this.c && ((b = this.d) == 3 || b == 4)) {
            return 1;
        }
        u1a u1aVar = ei0Var.r;
        int i = this.b;
        Object[] objArr = u1aVar != u1aVarArr[i];
        boolean q = cccVar.q(i);
        if (!q || objArr != false) {
            if (!ei0Var.E) {
                aa4 aa4Var = ((aa4[]) cccVar.d)[i];
                int length = aa4Var != null ? aa4Var.length() : 0;
                fs4[] fs4VarArr = new fs4[length];
                for (int i2 = 0; i2 < length; i2++) {
                    aa4Var.getClass();
                    fs4VarArr[i2] = aa4Var.i(i2);
                }
                u1a u1aVar2 = u1aVarArr[i];
                u1aVar2.getClass();
                ei0Var.C(fs4VarArr, u1aVar2, a07Var.e(), a07Var.p, a07Var.g.a);
                return 3;
            }
            if (!ei0Var.n()) {
                return 0;
            }
            a(ei0Var, bf3Var);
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
            a7f.p(b2 == 1);
            ei0Var.n = (byte) 2;
            ei0Var.w();
            return;
        }
        ei0 ei0Var2 = this.c;
        if (ei0Var2 == null || (b = ei0Var2.n) != 1 || this.d == 4) {
            return;
        }
        a7f.p(b == 1);
        ei0Var2.n = (byte) 2;
        ei0Var2.w();
    }
}
