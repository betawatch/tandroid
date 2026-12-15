// default package

import android.util.Pair;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class fs6 extends ked {
    public final boolean l;
    public final i2c m;
    public final g2c n;
    public ds6 o;
    public cs6 p;
    public boolean q;
    public boolean r;
    public boolean s;

    public fs6(bi0 bi0Var, boolean z) {
        super(bi0Var);
        this.l = z && bi0Var.j();
        this.m = new i2c();
        this.n = new g2c();
        j2c h = bi0Var.h();
        if (h == null) {
            this.o = new ds6(new es6(bi0Var.i()), i2c.p, ds6.h);
        } else {
            this.o = new ds6(h, null, null);
            this.s = true;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x00c9  */
    @Override // ked
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A(j2c j2cVar) {
        long j;
        ds6 ds6Var;
        cs6 cs6Var;
        Object obj;
        a67 a;
        ds6 ds6Var2;
        if (this.r) {
            ds6 ds6Var3 = this.o;
            this.o = new ds6(j2cVar, ds6Var3.f, ds6Var3.g);
            cs6 cs6Var2 = this.p;
            if (cs6Var2 != null) {
                D(cs6Var2.h);
            }
        } else if (j2cVar.p()) {
            if (this.s) {
                ds6 ds6Var4 = this.o;
                ds6Var2 = new ds6(j2cVar, ds6Var4.f, ds6Var4.g);
            } else {
                ds6Var2 = new ds6(j2cVar, i2c.p, ds6.h);
            }
            this.o = ds6Var2;
        } else {
            i2c i2cVar = this.m;
            j2cVar.n(0, i2cVar);
            long j2 = i2cVar.k;
            Object obj2 = i2cVar.a;
            cs6 cs6Var3 = this.p;
            g2c g2cVar = this.n;
            if (cs6Var3 != null) {
                long j3 = cs6Var3.b;
                this.o.g(cs6Var3.a.a, g2cVar);
                long j4 = g2cVar.e + j3;
                this.o.m(0, i2cVar, 0L);
                if (j4 != i2cVar.k) {
                    j = j4;
                    Pair i = j2cVar.i(i2cVar, g2cVar, 0, j);
                    Object obj3 = i.first;
                    long longValue = ((Long) i.second).longValue();
                    if (this.s) {
                        ds6Var = new ds6(j2cVar, obj2, obj3);
                    } else {
                        ds6 ds6Var5 = this.o;
                        ds6Var = new ds6(j2cVar, ds6Var5.f, ds6Var5.g);
                    }
                    this.o = ds6Var;
                    cs6Var = this.p;
                    if (cs6Var != null && D(longValue)) {
                        a67 a67Var = cs6Var.a;
                        obj = a67Var.a;
                        if (this.o.g != null && obj.equals(ds6.h)) {
                            obj = this.o.g;
                        }
                        a = a67Var.a(obj);
                        this.s = true;
                        this.r = true;
                        n(this.o);
                        if (a != null) {
                            cs6 cs6Var4 = this.p;
                            cs6Var4.getClass();
                            cs6Var4.b(a);
                            return;
                        }
                        return;
                    }
                }
            }
            j = j2;
            Pair i2 = j2cVar.i(i2cVar, g2cVar, 0, j);
            Object obj32 = i2.first;
            long longValue2 = ((Long) i2.second).longValue();
            if (this.s) {
            }
            this.o = ds6Var;
            cs6Var = this.p;
            if (cs6Var != null) {
                a67 a67Var2 = cs6Var.a;
                obj = a67Var2.a;
                if (this.o.g != null) {
                    obj = this.o.g;
                }
                a = a67Var2.a(obj);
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

    @Override // ked
    public final void B() {
        if (this.l) {
            return;
        }
        this.q = true;
        y(null, this.k);
    }

    @Override // bi0
    /* renamed from: C, reason: merged with bridge method [inline-methods] */
    public final cs6 c(a67 a67Var, w37 w37Var, long j) {
        cs6 cs6Var = new cs6(a67Var, w37Var, j);
        m7f.p(cs6Var.d == null);
        bi0 bi0Var = this.k;
        cs6Var.d = bi0Var;
        if (!this.r) {
            this.p = cs6Var;
            if (!this.q) {
                this.q = true;
                y(null, bi0Var);
            }
            return cs6Var;
        }
        Object obj = a67Var.a;
        if (this.o.g != null && obj.equals(ds6.h)) {
            obj = this.o.g;
        }
        cs6Var.b(a67Var.a(obj));
        return cs6Var;
    }

    public final boolean D(long j) {
        cs6 cs6Var = this.p;
        int b = this.o.b(cs6Var.a.a);
        if (b == -1) {
            return false;
        }
        ds6 ds6Var = this.o;
        g2c g2cVar = this.n;
        ds6Var.f(b, g2cVar, false);
        long j2 = g2cVar.d;
        if (j2 != -9223372036854775807L && j >= j2) {
            j = Math.max(0L, j2 - 1);
        }
        cs6Var.h = j;
        return true;
    }

    @Override // ked, bi0
    public final boolean a(lz6 lz6Var) {
        return this.k.a(lz6Var);
    }

    @Override // bi0
    public final void o(d07 d07Var) {
        cs6 cs6Var = (cs6) d07Var;
        if (cs6Var.e != null) {
            bi0 bi0Var = cs6Var.d;
            bi0Var.getClass();
            bi0Var.o(cs6Var.e);
        }
        if (d07Var == this.p) {
            this.p = null;
        }
    }

    @Override // st2, bi0
    public final void q() {
        this.r = false;
        this.q = false;
        super.q();
    }

    @Override // ked, bi0
    public final void t(lz6 lz6Var) {
        if (this.s) {
            ds6 ds6Var = this.o;
            j2c j2cVar = ds6Var.e;
            this.o = new ds6(j2cVar instanceof v2c ? new v2c(((v2c) j2cVar).e, lz6Var) : new v2c(j2cVar, lz6Var), ds6Var.f, ds6Var.g);
        } else {
            this.o = new ds6(new es6(lz6Var), i2c.p, ds6.h);
        }
        this.k.t(lz6Var);
    }

    @Override // ked
    public final a67 z(a67 a67Var) {
        Object obj = a67Var.a;
        Object obj2 = this.o.g;
        if (obj2 != null && obj2.equals(obj)) {
            obj = ds6.h;
        }
        return a67Var.a(obj);
    }
}
