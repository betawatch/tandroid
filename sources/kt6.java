// default package

import android.util.Pair;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class kt6 extends whd {
    public final boolean l;
    public final x4c m;
    public final v4c n;
    public it6 o;
    public ht6 p;
    public boolean q;
    public boolean r;
    public boolean s;

    public kt6(bi0 bi0Var, boolean z) {
        super(bi0Var);
        this.l = z && bi0Var.j();
        this.m = new x4c();
        this.n = new v4c();
        y4c h = bi0Var.h();
        if (h == null) {
            this.o = new it6(new jt6(bi0Var.i()), x4c.p, it6.h);
        } else {
            this.o = new it6(h, null, null);
            this.s = true;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x00c9  */
    @Override // whd
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A(y4c y4cVar) {
        long j;
        it6 it6Var;
        ht6 ht6Var;
        Object obj;
        f77 a;
        it6 it6Var2;
        if (this.r) {
            it6 it6Var3 = this.o;
            this.o = new it6(y4cVar, it6Var3.f, it6Var3.g);
            ht6 ht6Var2 = this.p;
            if (ht6Var2 != null) {
                D(ht6Var2.h);
            }
        } else if (y4cVar.p()) {
            if (this.s) {
                it6 it6Var4 = this.o;
                it6Var2 = new it6(y4cVar, it6Var4.f, it6Var4.g);
            } else {
                it6Var2 = new it6(y4cVar, x4c.p, it6.h);
            }
            this.o = it6Var2;
        } else {
            x4c x4cVar = this.m;
            y4cVar.n(0, x4cVar);
            long j2 = x4cVar.k;
            Object obj2 = x4cVar.a;
            ht6 ht6Var3 = this.p;
            v4c v4cVar = this.n;
            if (ht6Var3 != null) {
                long j3 = ht6Var3.b;
                this.o.g(ht6Var3.a.a, v4cVar);
                long j4 = v4cVar.e + j3;
                this.o.m(0, x4cVar, 0L);
                if (j4 != x4cVar.k) {
                    j = j4;
                    Pair i = y4cVar.i(x4cVar, v4cVar, 0, j);
                    Object obj3 = i.first;
                    long longValue = ((Long) i.second).longValue();
                    if (this.s) {
                        it6Var = new it6(y4cVar, obj2, obj3);
                    } else {
                        it6 it6Var5 = this.o;
                        it6Var = new it6(y4cVar, it6Var5.f, it6Var5.g);
                    }
                    this.o = it6Var;
                    ht6Var = this.p;
                    if (ht6Var != null && D(longValue)) {
                        f77 f77Var = ht6Var.a;
                        obj = f77Var.a;
                        if (this.o.g != null && obj.equals(it6.h)) {
                            obj = this.o.g;
                        }
                        a = f77Var.a(obj);
                        this.s = true;
                        this.r = true;
                        n(this.o);
                        if (a != null) {
                            ht6 ht6Var4 = this.p;
                            ht6Var4.getClass();
                            ht6Var4.b(a);
                            return;
                        }
                        return;
                    }
                }
            }
            j = j2;
            Pair i2 = y4cVar.i(x4cVar, v4cVar, 0, j);
            Object obj32 = i2.first;
            long longValue2 = ((Long) i2.second).longValue();
            if (this.s) {
            }
            this.o = it6Var;
            ht6Var = this.p;
            if (ht6Var != null) {
                f77 f77Var2 = ht6Var.a;
                obj = f77Var2.a;
                if (this.o.g != null) {
                    obj = this.o.g;
                }
                a = f77Var2.a(obj);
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

    @Override // whd
    public final void B() {
        if (this.l) {
            return;
        }
        this.q = true;
        y(null, this.k);
    }

    @Override // bi0
    /* renamed from: C, reason: merged with bridge method [inline-methods] */
    public final ht6 c(f77 f77Var, ue3 ue3Var, long j) {
        ht6 ht6Var = new ht6(f77Var, ue3Var, j);
        uaf.p(ht6Var.d == null);
        bi0 bi0Var = this.k;
        ht6Var.d = bi0Var;
        if (!this.r) {
            this.p = ht6Var;
            if (!this.q) {
                this.q = true;
                y(null, bi0Var);
            }
            return ht6Var;
        }
        Object obj = f77Var.a;
        if (this.o.g != null && obj.equals(it6.h)) {
            obj = this.o.g;
        }
        ht6Var.b(f77Var.a(obj));
        return ht6Var;
    }

    public final boolean D(long j) {
        ht6 ht6Var = this.p;
        int b = this.o.b(ht6Var.a.a);
        if (b == -1) {
            return false;
        }
        it6 it6Var = this.o;
        v4c v4cVar = this.n;
        it6Var.f(b, v4cVar, false);
        long j2 = v4cVar.d;
        if (j2 != -9223372036854775807L && j >= j2) {
            j = Math.max(0L, j2 - 1);
        }
        ht6Var.h = j;
        return true;
    }

    @Override // whd, bi0
    public final boolean a(p07 p07Var) {
        return this.k.a(p07Var);
    }

    @Override // bi0
    public final void o(h17 h17Var) {
        ht6 ht6Var = (ht6) h17Var;
        if (ht6Var.e != null) {
            bi0 bi0Var = ht6Var.d;
            bi0Var.getClass();
            bi0Var.o(ht6Var.e);
        }
        if (h17Var == this.p) {
            this.p = null;
        }
    }

    @Override // qt2, bi0
    public final void q() {
        this.r = false;
        this.q = false;
        super.q();
    }

    @Override // whd, bi0
    public final void t(p07 p07Var) {
        if (this.s) {
            it6 it6Var = this.o;
            y4c y4cVar = it6Var.e;
            this.o = new it6(y4cVar instanceof n5c ? new n5c(((n5c) y4cVar).e, p07Var) : new n5c(y4cVar, p07Var), it6Var.f, it6Var.g);
        } else {
            this.o = new it6(new jt6(p07Var), x4c.p, it6.h);
        }
        this.k.t(p07Var);
    }

    @Override // whd
    public final f77 z(f77 f77Var) {
        Object obj = f77Var.a;
        Object obj2 = this.o.g;
        if (obj2 != null && obj2.equals(obj)) {
            obj = it6.h;
        }
        return f77Var.a(obj);
    }
}
