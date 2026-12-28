// default package

import android.util.Pair;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class gs6 extends b1g {
    public final boolean l;
    public final bne m;
    public final zme n;
    public es6 o;
    public ds6 p;
    public boolean q;
    public boolean r;
    public boolean s;

    public gs6(ri0 ri0Var, boolean z) {
        super(ri0Var);
        this.l = z && ri0Var.j();
        this.m = new bne();
        this.n = new zme();
        cne h = ri0Var.h();
        if (h == null) {
            this.o = new es6(new fs6(ri0Var.i()), bne.p, es6.h);
        } else {
            this.o = new es6(h, null, null);
            this.s = true;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x00c9  */
    @Override // b1g
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A(cne cneVar) {
        long j;
        es6 es6Var;
        ds6 ds6Var;
        Object obj;
        a67 a;
        es6 es6Var2;
        if (this.r) {
            es6 es6Var3 = this.o;
            this.o = new es6(cneVar, es6Var3.f, es6Var3.g);
            ds6 ds6Var2 = this.p;
            if (ds6Var2 != null) {
                D(ds6Var2.h);
            }
        } else if (cneVar.p()) {
            if (this.s) {
                es6 es6Var4 = this.o;
                es6Var2 = new es6(cneVar, es6Var4.f, es6Var4.g);
            } else {
                es6Var2 = new es6(cneVar, bne.p, es6.h);
            }
            this.o = es6Var2;
        } else {
            bne bneVar = this.m;
            cneVar.n(0, bneVar);
            long j2 = bneVar.k;
            Object obj2 = bneVar.a;
            ds6 ds6Var3 = this.p;
            zme zmeVar = this.n;
            if (ds6Var3 != null) {
                long j3 = ds6Var3.b;
                this.o.g(ds6Var3.a.a, zmeVar);
                long j4 = zmeVar.e + j3;
                this.o.m(0, bneVar, 0L);
                if (j4 != bneVar.k) {
                    j = j4;
                    Pair i = cneVar.i(bneVar, zmeVar, 0, j);
                    Object obj3 = i.first;
                    long longValue = ((Long) i.second).longValue();
                    if (this.s) {
                        es6Var = new es6(cneVar, obj2, obj3);
                    } else {
                        es6 es6Var5 = this.o;
                        es6Var = new es6(cneVar, es6Var5.f, es6Var5.g);
                    }
                    this.o = es6Var;
                    ds6Var = this.p;
                    if (ds6Var != null && D(longValue)) {
                        a67 a67Var = ds6Var.a;
                        obj = a67Var.a;
                        if (this.o.g != null && obj.equals(es6.h)) {
                            obj = this.o.g;
                        }
                        a = a67Var.a(obj);
                        this.s = true;
                        this.r = true;
                        n(this.o);
                        if (a != null) {
                            ds6 ds6Var4 = this.p;
                            ds6Var4.getClass();
                            ds6Var4.a(a);
                            return;
                        }
                        return;
                    }
                }
            }
            j = j2;
            Pair i2 = cneVar.i(bneVar, zmeVar, 0, j);
            Object obj32 = i2.first;
            long longValue2 = ((Long) i2.second).longValue();
            if (this.s) {
            }
            this.o = es6Var;
            ds6Var = this.p;
            if (ds6Var != null) {
                a67 a67Var2 = ds6Var.a;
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

    @Override // b1g
    public final void B() {
        if (this.l) {
            return;
        }
        this.q = true;
        y(null, this.k);
    }

    @Override // ri0
    /* renamed from: C, reason: merged with bridge method [inline-methods] */
    public final ds6 c(a67 a67Var, bl2 bl2Var, long j) {
        ds6 ds6Var = new ds6(a67Var, bl2Var, j);
        evh.q(ds6Var.d == null);
        ri0 ri0Var = this.k;
        ds6Var.d = ri0Var;
        if (!this.r) {
            this.p = ds6Var;
            if (!this.q) {
                this.q = true;
                y(null, ri0Var);
            }
            return ds6Var;
        }
        Object obj = a67Var.a;
        if (this.o.g != null && obj.equals(es6.h)) {
            obj = this.o.g;
        }
        ds6Var.a(a67Var.a(obj));
        return ds6Var;
    }

    public final boolean D(long j) {
        ds6 ds6Var = this.p;
        int b = this.o.b(ds6Var.a.a);
        if (b == -1) {
            return false;
        }
        es6 es6Var = this.o;
        zme zmeVar = this.n;
        es6Var.f(b, zmeVar, false);
        long j2 = zmeVar.d;
        if (j2 != -9223372036854775807L && j >= j2) {
            j = Math.max(0L, j2 - 1);
        }
        ds6Var.h = j;
        return true;
    }

    @Override // b1g, ri0
    public final boolean a(nz6 nz6Var) {
        return this.k.a(nz6Var);
    }

    @Override // ri0
    public final void o(f07 f07Var) {
        ds6 ds6Var = (ds6) f07Var;
        if (ds6Var.e != null) {
            ri0 ri0Var = ds6Var.d;
            ri0Var.getClass();
            ri0Var.o(ds6Var.e);
        }
        if (f07Var == this.p) {
            this.p = null;
        }
    }

    @Override // dt2, ri0
    public final void q() {
        this.r = false;
        this.q = false;
        super.q();
    }

    @Override // b1g, ri0
    public final void t(nz6 nz6Var) {
        if (this.s) {
            es6 es6Var = this.o;
            cne cneVar = es6Var.e;
            this.o = new es6(cneVar instanceof rne ? new rne(((rne) cneVar).e, nz6Var) : new rne(cneVar, nz6Var), es6Var.f, es6Var.g);
        } else {
            this.o = new es6(new fs6(nz6Var), bne.p, es6.h);
        }
        this.k.t(nz6Var);
    }

    @Override // b1g
    public final a67 z(a67 a67Var) {
        Object obj = a67Var.a;
        Object obj2 = this.o.g;
        if (obj2 != null && obj2.equals(obj)) {
            obj = es6.h;
        }
        return a67Var.a(obj);
    }
}
