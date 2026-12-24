// default package

import j$.util.Objects;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class ol9 {
    public final ei0 a;
    public final int b;
    public final ei0 c;
    public byte d = 0;
    public boolean e = false;
    public boolean f = false;

    public ol9(ei0 ei0Var, ei0 ei0Var2, int i) {
        this.a = ei0Var;
        this.b = i;
        this.c = ei0Var2;
    }

    public static void b(ei0 ei0Var) {
        byte b = ei0Var.n;
        if (b == 2) {
            uaf.p(b == 2);
            ei0Var.n = (byte) 1;
            ei0Var.x();
        }
    }

    public static boolean k(ei0 ei0Var) {
        return ei0Var.n != 0;
    }

    public static void o(ei0 ei0Var, long j) {
        ei0Var.E = true;
        if (ei0Var instanceof lyb) {
            lyb lybVar = (lyb) ei0Var;
            uaf.p(lybVar.E);
            lybVar.c0 = j;
        }
    }

    public final void a(ei0 ei0Var, xe3 xe3Var) {
        uaf.p(this.a == ei0Var || this.c == ei0Var);
        if (k(ei0Var)) {
            if (ei0Var == ((ei0) xe3Var.e)) {
                xe3Var.f = null;
                xe3Var.e = null;
                xe3Var.a = true;
            }
            b(ei0Var);
            uaf.p(ei0Var.n == 1);
            ei0Var.c.k();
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

    public final ei0 d(i17 i17Var) {
        t3a t3aVar;
        if (i17Var == null || (t3aVar = i17Var.c[this.b]) == null) {
            return null;
        }
        ei0 ei0Var = this.a;
        if (ei0Var.r == t3aVar) {
            return ei0Var;
        }
        ei0 ei0Var2 = this.c;
        if (ei0Var2 == null || ei0Var2.r != t3aVar) {
            return null;
        }
        return ei0Var2;
    }

    public final boolean e(i17 i17Var, ei0 ei0Var) {
        if (ei0Var == null) {
            return true;
        }
        t3a[] t3aVarArr = i17Var.c;
        int i = this.b;
        t3a t3aVar = t3aVarArr[i];
        t3a t3aVar2 = ei0Var.r;
        if (t3aVar2 == null) {
            return true;
        }
        if (t3aVar2 == t3aVar) {
            if (t3aVar == null || ei0Var.m()) {
                return true;
            }
            i17 i17Var2 = i17Var.m;
            if (i17Var.g.f && i17Var2 != null && i17Var2.e && ((ei0Var instanceof lyb) || (ei0Var instanceof un7) || ei0Var.y >= i17Var2.e())) {
                return true;
            }
        }
        do {
            i17Var = i17Var.m;
            if (i17Var == null) {
                return false;
            }
        } while (!Objects.equals(i17Var.c[i], ei0Var.r));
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

    public final boolean h(i17 i17Var) {
        byte b = this.d;
        boolean z = (b == 2 || b == 5) && d(i17Var) == this.a;
        byte b2 = this.d;
        return z || ((b2 == 3 || b2 == 4) && d(i17Var) == this.c);
    }

    public final boolean i(i17 i17Var) {
        return d(i17Var) != null;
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
                uaf.p(ei0Var.n == 0);
                ei0Var.c.k();
                ei0Var.v();
                this.e = false;
                return;
            }
            return;
        }
        if (this.f) {
            ei0 ei0Var2 = this.c;
            ei0Var2.getClass();
            uaf.p(ei0Var2.n == 0);
            ei0Var2.c.k();
            ei0Var2.v();
            this.f = false;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int m(ei0 ei0Var, i17 i17Var, bs6 bs6Var, xe3 xe3Var) {
        ei0 ei0Var2;
        byte b;
        byte b2;
        t3a[] t3aVarArr = i17Var.c;
        if (ei0Var == null || ei0Var.n == 0 || (ei0Var == (ei0Var2 = this.a) && ((b2 = this.d) == 2 || b2 == 5))) {
            return 1;
        }
        if (ei0Var == this.c && ((b = this.d) == 3 || b == 4)) {
            return 1;
        }
        t3a t3aVar = ei0Var.r;
        int i = this.b;
        Object[] objArr = t3aVar != t3aVarArr[i];
        boolean r = bs6Var.r(i);
        if (!r || objArr != false) {
            if (!ei0Var.E) {
                aa4 aa4Var = ((aa4[]) bs6Var.d)[i];
                int length = aa4Var != null ? aa4Var.length() : 0;
                is4[] is4VarArr = new is4[length];
                for (int i2 = 0; i2 < length; i2++) {
                    aa4Var.getClass();
                    is4VarArr[i2] = aa4Var.i(i2);
                }
                t3a t3aVar2 = t3aVarArr[i];
                t3aVar2.getClass();
                ei0Var.C(is4VarArr, t3aVar2, i17Var.e(), i17Var.p, i17Var.g.a);
                return 3;
            }
            if (!ei0Var.n()) {
                return 0;
            }
            a(ei0Var, xe3Var);
            if (!r || g()) {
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
            uaf.p(b2 == 1);
            ei0Var.n = (byte) 2;
            ei0Var.w();
            return;
        }
        ei0 ei0Var2 = this.c;
        if (ei0Var2 == null || (b = ei0Var2.n) != 1 || this.d == 4) {
            return;
        }
        uaf.p(b == 1);
        ei0Var2.n = (byte) 2;
        ei0Var2.w();
    }
}
