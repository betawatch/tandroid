// default package

import android.util.Pair;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class es6 extends ied {
    public final boolean l;
    public final g2c m;
    public final e2c n;
    public cs6 o;
    public bs6 p;
    public boolean q;
    public boolean r;
    public boolean s;

    public es6(bi0 bi0Var, boolean z) {
        super(bi0Var);
        this.l = z && bi0Var.j();
        this.m = new g2c();
        this.n = new e2c();
        h2c h = bi0Var.h();
        if (h == null) {
            this.o = new cs6(new ds6(bi0Var.i()), g2c.p, cs6.h);
        } else {
            this.o = new cs6(h, null, null);
            this.s = true;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x00c9  */
    @Override // ied
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A(h2c h2cVar) {
        long j;
        cs6 cs6Var;
        bs6 bs6Var;
        Object obj;
        z57 a;
        cs6 cs6Var2;
        if (this.r) {
            cs6 cs6Var3 = this.o;
            this.o = new cs6(h2cVar, cs6Var3.f, cs6Var3.g);
            bs6 bs6Var2 = this.p;
            if (bs6Var2 != null) {
                D(bs6Var2.h);
            }
        } else if (h2cVar.p()) {
            if (this.s) {
                cs6 cs6Var4 = this.o;
                cs6Var2 = new cs6(h2cVar, cs6Var4.f, cs6Var4.g);
            } else {
                cs6Var2 = new cs6(h2cVar, g2c.p, cs6.h);
            }
            this.o = cs6Var2;
        } else {
            g2c g2cVar = this.m;
            h2cVar.n(0, g2cVar);
            long j2 = g2cVar.k;
            Object obj2 = g2cVar.a;
            bs6 bs6Var3 = this.p;
            e2c e2cVar = this.n;
            if (bs6Var3 != null) {
                long j3 = bs6Var3.b;
                this.o.g(bs6Var3.a.a, e2cVar);
                long j4 = e2cVar.e + j3;
                this.o.m(0, g2cVar, 0L);
                if (j4 != g2cVar.k) {
                    j = j4;
                    Pair i = h2cVar.i(g2cVar, e2cVar, 0, j);
                    Object obj3 = i.first;
                    long longValue = ((Long) i.second).longValue();
                    if (this.s) {
                        cs6Var = new cs6(h2cVar, obj2, obj3);
                    } else {
                        cs6 cs6Var5 = this.o;
                        cs6Var = new cs6(h2cVar, cs6Var5.f, cs6Var5.g);
                    }
                    this.o = cs6Var;
                    bs6Var = this.p;
                    if (bs6Var != null && D(longValue)) {
                        z57 z57Var = bs6Var.a;
                        obj = z57Var.a;
                        if (this.o.g != null && obj.equals(cs6.h)) {
                            obj = this.o.g;
                        }
                        a = z57Var.a(obj);
                        this.s = true;
                        this.r = true;
                        n(this.o);
                        if (a != null) {
                            bs6 bs6Var4 = this.p;
                            bs6Var4.getClass();
                            bs6Var4.b(a);
                            return;
                        }
                        return;
                    }
                }
            }
            j = j2;
            Pair i2 = h2cVar.i(g2cVar, e2cVar, 0, j);
            Object obj32 = i2.first;
            long longValue2 = ((Long) i2.second).longValue();
            if (this.s) {
            }
            this.o = cs6Var;
            bs6Var = this.p;
            if (bs6Var != null) {
                z57 z57Var2 = bs6Var.a;
                obj = z57Var2.a;
                if (this.o.g != null) {
                    obj = this.o.g;
                }
                a = z57Var2.a(obj);
                this.s = true;
                this.r = true;
                n(this.o);
                if (a != null) {
                }
            }
        }
        a = null;
        this.s = true;
        this.r = true;
        n(this.o);
        if (a != null) {
        }
    }

    @Override // ied
    public final void B() {
        if (this.l) {
            return;
        }
        this.q = true;
        y(null, this.k);
    }

    @Override // bi0
    /* renamed from: C, reason: merged with bridge method [inline-methods] */
    public final bs6 c(z57 z57Var, v37 v37Var, long j) {
        bs6 bs6Var = new bs6(z57Var, v37Var, j);
        k7f.p(bs6Var.d == null);
        bi0 bi0Var = this.k;
        bs6Var.d = bi0Var;
        if (!this.r) {
            this.p = bs6Var;
            if (!this.q) {
                this.q = true;
                y(null, bi0Var);
            }
            return bs6Var;
        }
        Object obj = z57Var.a;
        if (this.o.g != null && obj.equals(cs6.h)) {
            obj = this.o.g;
        }
        bs6Var.b(z57Var.a(obj));
        return bs6Var;
    }

    public final boolean D(long j) {
        bs6 bs6Var = this.p;
        int b = this.o.b(bs6Var.a.a);
        if (b == -1) {
            return false;
        }
        cs6 cs6Var = this.o;
        e2c e2cVar = this.n;
        cs6Var.f(b, e2cVar, false);
        long j2 = e2cVar.d;
        if (j2 != -9223372036854775807L && j >= j2) {
            j = Math.max(0L, j2 - 1);
        }
        bs6Var.h = j;
        return true;
    }

    @Override // ied, bi0
    public final boolean a(kz6 kz6Var) {
        return this.k.a(kz6Var);
    }

    @Override // bi0
    public final void o(c07 c07Var) {
        bs6 bs6Var = (bs6) c07Var;
        if (bs6Var.e != null) {
            bi0 bi0Var = bs6Var.d;
            bi0Var.getClass();
            bi0Var.o(bs6Var.e);
        }
        if (c07Var == this.p) {
            this.p = null;
        }
    }

    @Override // st2, bi0
    public final void q() {
        this.r = false;
        this.q = false;
        super.q();
    }

    @Override // ied, bi0
    public final void t(kz6 kz6Var) {
        if (this.s) {
            cs6 cs6Var = this.o;
            h2c h2cVar = cs6Var.e;
            this.o = new cs6(h2cVar instanceof t2c ? new t2c(((t2c) h2cVar).e, kz6Var) : new t2c(h2cVar, kz6Var), cs6Var.f, cs6Var.g);
        } else {
            this.o = new cs6(new ds6(kz6Var), g2c.p, cs6.h);
        }
        this.k.t(kz6Var);
    }

    @Override // ied
    public final z57 z(z57 z57Var) {
        Object obj = z57Var.a;
        Object obj2 = this.o.g;
        if (obj2 != null && obj2.equals(obj)) {
            obj = cs6.h;
        }
        return z57Var.a(obj);
    }
}
