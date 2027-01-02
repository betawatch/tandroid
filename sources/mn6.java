// default package

import android.util.Pair;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class mn6 extends icg {
    public final boolean l;
    public final cze m;
    public final aze n;
    public kn6 o;
    public jn6 p;
    public boolean q;
    public boolean r;
    public boolean s;

    public mn6(ki0 ki0Var, boolean z) {
        super(ki0Var);
        this.l = z && ki0Var.j();
        this.m = new cze();
        this.n = new aze();
        dze h = ki0Var.h();
        if (h == null) {
            this.o = new kn6(new ln6(ki0Var.i()), cze.p, kn6.h);
        } else {
            this.o = new kn6(h, null, null);
            this.s = true;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x00c9  */
    @Override // icg
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A(dze dzeVar) {
        long j;
        kn6 kn6Var;
        jn6 jn6Var;
        Object obj;
        c17 a;
        kn6 kn6Var2;
        if (this.r) {
            kn6 kn6Var3 = this.o;
            this.o = new kn6(dzeVar, kn6Var3.f, kn6Var3.g);
            jn6 jn6Var2 = this.p;
            if (jn6Var2 != null) {
                D(jn6Var2.h);
            }
        } else if (dzeVar.p()) {
            if (this.s) {
                kn6 kn6Var4 = this.o;
                kn6Var2 = new kn6(dzeVar, kn6Var4.f, kn6Var4.g);
            } else {
                kn6Var2 = new kn6(dzeVar, cze.p, kn6.h);
            }
            this.o = kn6Var2;
        } else {
            cze czeVar = this.m;
            dzeVar.n(0, czeVar);
            long j2 = czeVar.k;
            Object obj2 = czeVar.a;
            jn6 jn6Var3 = this.p;
            aze azeVar = this.n;
            if (jn6Var3 != null) {
                long j3 = jn6Var3.b;
                this.o.g(jn6Var3.a.a, azeVar);
                long j4 = azeVar.e + j3;
                this.o.m(0, czeVar, 0L);
                if (j4 != czeVar.k) {
                    j = j4;
                    Pair i = dzeVar.i(czeVar, azeVar, 0, j);
                    Object obj3 = i.first;
                    long longValue = ((Long) i.second).longValue();
                    if (this.s) {
                        kn6Var = new kn6(dzeVar, obj2, obj3);
                    } else {
                        kn6 kn6Var5 = this.o;
                        kn6Var = new kn6(dzeVar, kn6Var5.f, kn6Var5.g);
                    }
                    this.o = kn6Var;
                    jn6Var = this.p;
                    if (jn6Var != null && D(longValue)) {
                        c17 c17Var = jn6Var.a;
                        obj = c17Var.a;
                        if (this.o.g != null && obj.equals(kn6.h)) {
                            obj = this.o.g;
                        }
                        a = c17Var.a(obj);
                        this.s = true;
                        this.r = true;
                        n(this.o);
                        if (a != null) {
                            jn6 jn6Var4 = this.p;
                            jn6Var4.getClass();
                            jn6Var4.c(a);
                            return;
                        }
                        return;
                    }
                }
            }
            j = j2;
            Pair i2 = dzeVar.i(czeVar, azeVar, 0, j);
            Object obj32 = i2.first;
            long longValue2 = ((Long) i2.second).longValue();
            if (this.s) {
            }
            this.o = kn6Var;
            jn6Var = this.p;
            if (jn6Var != null) {
                c17 c17Var2 = jn6Var.a;
                obj = c17Var2.a;
                if (this.o.g != null) {
                    obj = this.o.g;
                }
                a = c17Var2.a(obj);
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

    @Override // icg
    public final void B() {
        if (this.l) {
            return;
        }
        this.q = true;
        y(null, this.k);
    }

    @Override // ki0
    /* renamed from: C, reason: merged with bridge method [inline-methods] */
    public final jn6 c(c17 c17Var, qg2 qg2Var, long j) {
        jn6 jn6Var = new jn6(c17Var, qg2Var, j);
        d7i.q(jn6Var.d == null);
        ki0 ki0Var = this.k;
        jn6Var.d = ki0Var;
        if (!this.r) {
            this.p = jn6Var;
            if (!this.q) {
                this.q = true;
                y(null, ki0Var);
            }
            return jn6Var;
        }
        Object obj = c17Var.a;
        if (this.o.g != null && obj.equals(kn6.h)) {
            obj = this.o.g;
        }
        jn6Var.c(c17Var.a(obj));
        return jn6Var;
    }

    public final boolean D(long j) {
        jn6 jn6Var = this.p;
        int b = this.o.b(jn6Var.a.a);
        if (b == -1) {
            return false;
        }
        kn6 kn6Var = this.o;
        aze azeVar = this.n;
        kn6Var.f(b, azeVar, false);
        long j2 = azeVar.d;
        if (j2 != -9223372036854775807L && j >= j2) {
            j = Math.max(0L, j2 - 1);
        }
        jn6Var.h = j;
        return true;
    }

    @Override // icg, ki0
    public final boolean a(pu6 pu6Var) {
        return this.k.a(pu6Var);
    }

    @Override // ki0
    public final void o(hv6 hv6Var) {
        jn6 jn6Var = (jn6) hv6Var;
        if (jn6Var.e != null) {
            ki0 ki0Var = jn6Var.d;
            ki0Var.getClass();
            ki0Var.o(jn6Var.e);
        }
        if (hv6Var == this.p) {
            this.p = null;
        }
    }

    @Override // sq2, ki0
    public final void q() {
        this.r = false;
        this.q = false;
        super.q();
    }

    @Override // icg, ki0
    public final void t(pu6 pu6Var) {
        if (this.s) {
            kn6 kn6Var = this.o;
            dze dzeVar = kn6Var.e;
            this.o = new kn6(dzeVar instanceof tze ? new tze(((tze) dzeVar).e, pu6Var) : new tze(dzeVar, pu6Var), kn6Var.f, kn6Var.g);
        } else {
            this.o = new kn6(new ln6(pu6Var), cze.p, kn6.h);
        }
        this.k.t(pu6Var);
    }

    @Override // icg
    public final c17 z(c17 c17Var) {
        Object obj = c17Var.a;
        Object obj2 = this.o.g;
        if (obj2 != null && obj2.equals(obj)) {
            obj = kn6.h;
        }
        return c17Var.a(obj);
    }
}
