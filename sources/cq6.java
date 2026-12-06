// default package

import android.util.Pair;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class cq6 extends vbd {
    public final boolean l;
    public final tzb m;
    public final rzb n;
    public aq6 o;
    public zp6 p;
    public boolean q;
    public boolean r;
    public boolean s;

    public cq6(uh0 uh0Var, boolean z) {
        super(uh0Var);
        this.l = z && uh0Var.j();
        this.m = new tzb();
        this.n = new rzb();
        uzb h = uh0Var.h();
        if (h == null) {
            this.o = new aq6(new bq6(uh0Var.i()), tzb.p, aq6.h);
        } else {
            this.o = new aq6(h, null, null);
            this.s = true;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x00c9  */
    @Override // vbd
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A(uzb uzbVar) {
        long j;
        aq6 aq6Var;
        zp6 zp6Var;
        Object obj;
        j47 a;
        aq6 aq6Var2;
        if (this.r) {
            aq6 aq6Var3 = this.o;
            this.o = new aq6(uzbVar, aq6Var3.f, aq6Var3.g);
            zp6 zp6Var2 = this.p;
            if (zp6Var2 != null) {
                D(zp6Var2.h);
            }
        } else if (uzbVar.p()) {
            if (this.s) {
                aq6 aq6Var4 = this.o;
                aq6Var2 = new aq6(uzbVar, aq6Var4.f, aq6Var4.g);
            } else {
                aq6Var2 = new aq6(uzbVar, tzb.p, aq6.h);
            }
            this.o = aq6Var2;
        } else {
            tzb tzbVar = this.m;
            uzbVar.n(0, tzbVar);
            long j2 = tzbVar.k;
            Object obj2 = tzbVar.a;
            zp6 zp6Var3 = this.p;
            rzb rzbVar = this.n;
            if (zp6Var3 != null) {
                long j3 = zp6Var3.b;
                this.o.g(zp6Var3.a.a, rzbVar);
                long j4 = rzbVar.e + j3;
                this.o.m(0, tzbVar, 0L);
                if (j4 != tzbVar.k) {
                    j = j4;
                    Pair i = uzbVar.i(tzbVar, rzbVar, 0, j);
                    Object obj3 = i.first;
                    long longValue = ((Long) i.second).longValue();
                    if (this.s) {
                        aq6Var = new aq6(uzbVar, obj2, obj3);
                    } else {
                        aq6 aq6Var5 = this.o;
                        aq6Var = new aq6(uzbVar, aq6Var5.f, aq6Var5.g);
                    }
                    this.o = aq6Var;
                    zp6Var = this.p;
                    if (zp6Var != null && D(longValue)) {
                        j47 j47Var = zp6Var.a;
                        obj = j47Var.a;
                        if (this.o.g != null && obj.equals(aq6.h)) {
                            obj = this.o.g;
                        }
                        a = j47Var.a(obj);
                        this.s = true;
                        this.r = true;
                        n(this.o);
                        if (a != null) {
                            zp6 zp6Var4 = this.p;
                            zp6Var4.getClass();
                            zp6Var4.b(a);
                            return;
                        }
                        return;
                    }
                }
            }
            j = j2;
            Pair i2 = uzbVar.i(tzbVar, rzbVar, 0, j);
            Object obj32 = i2.first;
            long longValue2 = ((Long) i2.second).longValue();
            if (this.s) {
            }
            this.o = aq6Var;
            zp6Var = this.p;
            if (zp6Var != null) {
                j47 j47Var2 = zp6Var.a;
                obj = j47Var2.a;
                if (this.o.g != null) {
                    obj = this.o.g;
                }
                a = j47Var2.a(obj);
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

    @Override // vbd
    public final void B() {
        if (this.l) {
            return;
        }
        this.q = true;
        y(null, this.k);
    }

    @Override // uh0
    /* renamed from: C, reason: merged with bridge method [inline-methods] */
    public final zp6 c(j47 j47Var, f27 f27Var, long j) {
        zp6 zp6Var = new zp6(j47Var, f27Var, j);
        u4f.p(zp6Var.d == null);
        uh0 uh0Var = this.k;
        zp6Var.d = uh0Var;
        if (!this.r) {
            this.p = zp6Var;
            if (!this.q) {
                this.q = true;
                y(null, uh0Var);
            }
            return zp6Var;
        }
        Object obj = j47Var.a;
        if (this.o.g != null && obj.equals(aq6.h)) {
            obj = this.o.g;
        }
        zp6Var.b(j47Var.a(obj));
        return zp6Var;
    }

    public final boolean D(long j) {
        zp6 zp6Var = this.p;
        int b = this.o.b(zp6Var.a.a);
        if (b == -1) {
            return false;
        }
        aq6 aq6Var = this.o;
        rzb rzbVar = this.n;
        aq6Var.f(b, rzbVar, false);
        long j2 = rzbVar.d;
        if (j2 != -9223372036854775807L && j >= j2) {
            j = Math.max(0L, j2 - 1);
        }
        zp6Var.h = j;
        return true;
    }

    @Override // vbd, uh0
    public final boolean a(tx6 tx6Var) {
        return this.k.a(tx6Var);
    }

    @Override // uh0
    public final void o(ly6 ly6Var) {
        zp6 zp6Var = (zp6) ly6Var;
        if (zp6Var.e != null) {
            uh0 uh0Var = zp6Var.d;
            uh0Var.getClass();
            uh0Var.o(zp6Var.e);
        }
        if (ly6Var == this.p) {
            this.p = null;
        }
    }

    @Override // ct2, uh0
    public final void q() {
        this.r = false;
        this.q = false;
        super.q();
    }

    @Override // vbd, uh0
    public final void t(tx6 tx6Var) {
        if (this.s) {
            aq6 aq6Var = this.o;
            uzb uzbVar = aq6Var.e;
            this.o = new aq6(uzbVar instanceof f0c ? new f0c(((f0c) uzbVar).e, tx6Var) : new f0c(uzbVar, tx6Var), aq6Var.f, aq6Var.g);
        } else {
            this.o = new aq6(new bq6(tx6Var), tzb.p, aq6.h);
        }
        this.k.t(tx6Var);
    }

    @Override // vbd
    public final j47 z(j47 j47Var) {
        Object obj = j47Var.a;
        Object obj2 = this.o.g;
        if (obj2 != null && obj2.equals(obj)) {
            obj = aq6.h;
        }
        return j47Var.a(obj);
    }
}
