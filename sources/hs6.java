// default package

import android.util.Pair;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class hs6 extends med {
    public final boolean l;
    public final k2c m;
    public final i2c n;
    public fs6 o;
    public es6 p;
    public boolean q;
    public boolean r;
    public boolean s;

    public hs6(bi0 bi0Var, boolean z) {
        super(bi0Var);
        this.l = z && bi0Var.j();
        this.m = new k2c();
        this.n = new i2c();
        l2c h = bi0Var.h();
        if (h == null) {
            this.o = new fs6(new gs6(bi0Var.i()), k2c.p, fs6.h);
        } else {
            this.o = new fs6(h, null, null);
            this.s = true;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x00c9  */
    @Override // med
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A(l2c l2cVar) {
        long j;
        fs6 fs6Var;
        es6 es6Var;
        Object obj;
        c67 a;
        fs6 fs6Var2;
        if (this.r) {
            fs6 fs6Var3 = this.o;
            this.o = new fs6(l2cVar, fs6Var3.f, fs6Var3.g);
            es6 es6Var2 = this.p;
            if (es6Var2 != null) {
                D(es6Var2.h);
            }
        } else if (l2cVar.p()) {
            if (this.s) {
                fs6 fs6Var4 = this.o;
                fs6Var2 = new fs6(l2cVar, fs6Var4.f, fs6Var4.g);
            } else {
                fs6Var2 = new fs6(l2cVar, k2c.p, fs6.h);
            }
            this.o = fs6Var2;
        } else {
            k2c k2cVar = this.m;
            l2cVar.n(0, k2cVar);
            long j2 = k2cVar.k;
            Object obj2 = k2cVar.a;
            es6 es6Var3 = this.p;
            i2c i2cVar = this.n;
            if (es6Var3 != null) {
                long j3 = es6Var3.b;
                this.o.g(es6Var3.a.a, i2cVar);
                long j4 = i2cVar.e + j3;
                this.o.m(0, k2cVar, 0L);
                if (j4 != k2cVar.k) {
                    j = j4;
                    Pair i = l2cVar.i(k2cVar, i2cVar, 0, j);
                    Object obj3 = i.first;
                    long longValue = ((Long) i.second).longValue();
                    if (this.s) {
                        fs6Var = new fs6(l2cVar, obj2, obj3);
                    } else {
                        fs6 fs6Var5 = this.o;
                        fs6Var = new fs6(l2cVar, fs6Var5.f, fs6Var5.g);
                    }
                    this.o = fs6Var;
                    es6Var = this.p;
                    if (es6Var != null && D(longValue)) {
                        c67 c67Var = es6Var.a;
                        obj = c67Var.a;
                        if (this.o.g != null && obj.equals(fs6.h)) {
                            obj = this.o.g;
                        }
                        a = c67Var.a(obj);
                        this.s = true;
                        this.r = true;
                        n(this.o);
                        if (a != null) {
                            es6 es6Var4 = this.p;
                            es6Var4.getClass();
                            es6Var4.b(a);
                            return;
                        }
                        return;
                    }
                }
            }
            j = j2;
            Pair i2 = l2cVar.i(k2cVar, i2cVar, 0, j);
            Object obj32 = i2.first;
            long longValue2 = ((Long) i2.second).longValue();
            if (this.s) {
            }
            this.o = fs6Var;
            es6Var = this.p;
            if (es6Var != null) {
                c67 c67Var2 = es6Var.a;
                obj = c67Var2.a;
                if (this.o.g != null) {
                    obj = this.o.g;
                }
                a = c67Var2.a(obj);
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

    @Override // med
    public final void B() {
        if (this.l) {
            return;
        }
        this.q = true;
        y(null, this.k);
    }

    @Override // bi0
    /* renamed from: C, reason: merged with bridge method [inline-methods] */
    public final es6 c(c67 c67Var, y37 y37Var, long j) {
        es6 es6Var = new es6(c67Var, y37Var, j);
        o7f.p(es6Var.d == null);
        bi0 bi0Var = this.k;
        es6Var.d = bi0Var;
        if (!this.r) {
            this.p = es6Var;
            if (!this.q) {
                this.q = true;
                y(null, bi0Var);
            }
            return es6Var;
        }
        Object obj = c67Var.a;
        if (this.o.g != null && obj.equals(fs6.h)) {
            obj = this.o.g;
        }
        es6Var.b(c67Var.a(obj));
        return es6Var;
    }

    public final boolean D(long j) {
        es6 es6Var = this.p;
        int b = this.o.b(es6Var.a.a);
        if (b == -1) {
            return false;
        }
        fs6 fs6Var = this.o;
        i2c i2cVar = this.n;
        fs6Var.f(b, i2cVar, false);
        long j2 = i2cVar.d;
        if (j2 != -9223372036854775807L && j >= j2) {
            j = Math.max(0L, j2 - 1);
        }
        es6Var.h = j;
        return true;
    }

    @Override // med, bi0
    public final boolean a(nz6 nz6Var) {
        return this.k.a(nz6Var);
    }

    @Override // bi0
    public final void o(f07 f07Var) {
        es6 es6Var = (es6) f07Var;
        if (es6Var.e != null) {
            bi0 bi0Var = es6Var.d;
            bi0Var.getClass();
            bi0Var.o(es6Var.e);
        }
        if (f07Var == this.p) {
            this.p = null;
        }
    }

    @Override // st2, bi0
    public final void q() {
        this.r = false;
        this.q = false;
        super.q();
    }

    @Override // med, bi0
    public final void t(nz6 nz6Var) {
        if (this.s) {
            fs6 fs6Var = this.o;
            l2c l2cVar = fs6Var.e;
            this.o = new fs6(l2cVar instanceof x2c ? new x2c(((x2c) l2cVar).e, nz6Var) : new x2c(l2cVar, nz6Var), fs6Var.f, fs6Var.g);
        } else {
            this.o = new fs6(new gs6(nz6Var), k2c.p, fs6.h);
        }
        this.k.t(nz6Var);
    }

    @Override // med
    public final c67 z(c67 c67Var) {
        Object obj = c67Var.a;
        Object obj2 = this.o.g;
        if (obj2 != null && obj2.equals(obj)) {
            obj = fs6.h;
        }
        return c67Var.a(obj);
    }
}
