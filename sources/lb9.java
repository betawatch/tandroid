// default package

import j$.util.Objects;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class lb9 {
    public final ni0 a;
    public final int b;
    public final ni0 c;
    public byte d = 0;
    public boolean e = false;
    public boolean f = false;

    public lb9(ni0 ni0Var, ni0 ni0Var2, int i) {
        this.a = ni0Var;
        this.b = i;
        this.c = ni0Var2;
    }

    public static void b(ni0 ni0Var) {
        byte b = ni0Var.n;
        if (b == 2) {
            d7i.q(b == 2);
            ni0Var.n = (byte) 1;
            ni0Var.x();
        }
    }

    public static boolean k(ni0 ni0Var) {
        return ni0Var.n != 0;
    }

    public static void o(ni0 ni0Var, long j) {
        ni0Var.H = true;
        if (ni0Var instanceof ate) {
            ate ateVar = (ate) ni0Var;
            d7i.q(ateVar.H);
            ateVar.f0 = j;
        }
    }

    public final void a(ni0 ni0Var, cc3 cc3Var) {
        d7i.q(this.a == ni0Var || this.c == ni0Var);
        if (k(ni0Var)) {
            if (ni0Var == ((ni0) cc3Var.e)) {
                cc3Var.f = null;
                cc3Var.e = null;
                cc3Var.a = true;
            }
            b(ni0Var);
            d7i.q(ni0Var.n == 1);
            ni0Var.c.t();
            ni0Var.n = (byte) 0;
            ni0Var.r = null;
            ni0Var.s = null;
            ni0Var.H = false;
            ni0Var.o();
            ni0Var.K = null;
            ni0Var.L = -9223372036854775807L;
        }
    }

    public final int c() {
        boolean k = k(this.a);
        ni0 ni0Var = this.c;
        return (k ? 1 : 0) + ((ni0Var == null || !k(ni0Var)) ? 0 : 1);
    }

    public final ni0 d(iv6 iv6Var) {
        ss9 ss9Var;
        if (iv6Var == null || (ss9Var = iv6Var.c[this.b]) == null) {
            return null;
        }
        ni0 ni0Var = this.a;
        if (ni0Var.r == ss9Var) {
            return ni0Var;
        }
        ni0 ni0Var2 = this.c;
        if (ni0Var2 == null || ni0Var2.r != ss9Var) {
            return null;
        }
        return ni0Var2;
    }

    public final boolean e(iv6 iv6Var, ni0 ni0Var) {
        if (ni0Var == null) {
            return true;
        }
        ss9[] ss9VarArr = iv6Var.c;
        int i = this.b;
        ss9 ss9Var = ss9VarArr[i];
        ss9 ss9Var2 = ni0Var.r;
        if (ss9Var2 == null) {
            return true;
        }
        if (ss9Var2 == ss9Var) {
            if (ss9Var == null || ni0Var.k()) {
                return true;
            }
            iv6 iv6Var2 = iv6Var.m;
            if (iv6Var.g.f && iv6Var2 != null && iv6Var2.e && ((ni0Var instanceof ate) || (ni0Var instanceof yg7) || ni0Var.y >= iv6Var2.e())) {
                return true;
            }
        }
        do {
            iv6Var = iv6Var.m;
            if (iv6Var == null) {
                return false;
            }
        } while (!Objects.equals(iv6Var.c[i], ni0Var.r));
        return true;
    }

    public final boolean f() {
        ni0 ni0Var = this.a;
        boolean l = k(ni0Var) ? ni0Var.l() : true;
        ni0 ni0Var2 = this.c;
        return (ni0Var2 == null || ni0Var2.n == 0) ? l : l & ni0Var2.l();
    }

    public final boolean g() {
        byte b = this.d;
        return b == 2 || b == 5 || b == 3 || b == 4;
    }

    public final boolean h(iv6 iv6Var) {
        byte b = this.d;
        boolean z = (b == 2 || b == 5) && d(iv6Var) == this.a;
        byte b2 = this.d;
        return z || ((b2 == 3 || b2 == 4) && d(iv6Var) == this.c);
    }

    public final boolean i(iv6 iv6Var) {
        return d(iv6Var) != null;
    }

    public final boolean j() {
        byte b = this.d;
        if (b == 0 || b == 2 || b == 5) {
            return k(this.a);
        }
        ni0 ni0Var = this.c;
        ni0Var.getClass();
        return ni0Var.n != 0;
    }

    public final void l(boolean z) {
        if (z) {
            if (this.e) {
                ni0 ni0Var = this.a;
                d7i.q(ni0Var.n == 0);
                ni0Var.c.t();
                ni0Var.v();
                this.e = false;
                return;
            }
            return;
        }
        if (this.f) {
            ni0 ni0Var2 = this.c;
            ni0Var2.getClass();
            d7i.q(ni0Var2.n == 0);
            ni0Var2.c.t();
            ni0Var2.v();
            this.f = false;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int m(ni0 ni0Var, iv6 iv6Var, hm6 hm6Var, cc3 cc3Var) {
        ni0 ni0Var2;
        byte b;
        byte b2;
        ss9[] ss9VarArr = iv6Var.c;
        if (ni0Var == null || ni0Var.n == 0 || (ni0Var == (ni0Var2 = this.a) && ((b2 = this.d) == 2 || b2 == 5))) {
            return 1;
        }
        if (ni0Var == this.c && ((b = this.d) == 3 || b == 4)) {
            return 1;
        }
        ss9 ss9Var = ni0Var.r;
        int i = this.b;
        Object[] objArr = ss9Var != ss9VarArr[i];
        boolean z = hm6Var.z(i);
        if (!z || objArr != false) {
            if (!ni0Var.H) {
                z64 z64Var = ((z64[]) hm6Var.d)[i];
                int length = z64Var != null ? z64Var.length() : 0;
                wo4[] wo4VarArr = new wo4[length];
                for (int i2 = 0; i2 < length; i2++) {
                    z64Var.getClass();
                    wo4VarArr[i2] = z64Var.i(i2);
                }
                ss9 ss9Var2 = ss9VarArr[i];
                ss9Var2.getClass();
                ni0Var.C(wo4VarArr, ss9Var2, iv6Var.e(), iv6Var.p, iv6Var.g.a);
                return 3;
            }
            if (!ni0Var.l()) {
                return 0;
            }
            a(ni0Var, cc3Var);
            if (!z || g()) {
                l(ni0Var == ni0Var2);
                return 1;
            }
        }
        return 1;
    }

    public final void n() {
        if (!k(this.a)) {
            l(true);
        }
        ni0 ni0Var = this.c;
        if (ni0Var == null || ni0Var.n != 0) {
            return;
        }
        l(false);
    }

    public final void p() {
        byte b;
        ni0 ni0Var = this.a;
        byte b2 = ni0Var.n;
        if (b2 == 1 && this.d != 5) {
            d7i.q(b2 == 1);
            ni0Var.n = (byte) 2;
            ni0Var.w();
            return;
        }
        ni0 ni0Var2 = this.c;
        if (ni0Var2 == null || (b = ni0Var2.n) != 1 || this.d == 4) {
            return;
        }
        d7i.q(b == 1);
        ni0Var2.n = (byte) 2;
        ni0Var2.w();
    }
}
