// default package

import android.util.Pair;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class un6 extends y7d {
    public final boolean l;
    public final wvb m;
    public final uvb n;
    public sn6 o;
    public rn6 p;
    public boolean q;
    public boolean r;
    public boolean s;

    public un6(rg0 rg0Var, boolean z) {
        super(rg0Var);
        this.l = z && rg0Var.j();
        this.m = new wvb();
        this.n = new uvb();
        xvb h = rg0Var.h();
        if (h == null) {
            this.o = new sn6(new tn6(rg0Var.i()), wvb.p, sn6.h);
        } else {
            this.o = new sn6(h, null, null);
            this.s = true;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x00c9  */
    @Override // y7d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A(xvb xvbVar) {
        long j;
        sn6 sn6Var;
        rn6 rn6Var;
        Object obj;
        a27 a;
        sn6 sn6Var2;
        if (this.r) {
            sn6 sn6Var3 = this.o;
            this.o = new sn6(xvbVar, sn6Var3.f, sn6Var3.g);
            rn6 rn6Var2 = this.p;
            if (rn6Var2 != null) {
                D(rn6Var2.h);
            }
        } else if (xvbVar.p()) {
            if (this.s) {
                sn6 sn6Var4 = this.o;
                sn6Var2 = new sn6(xvbVar, sn6Var4.f, sn6Var4.g);
            } else {
                sn6Var2 = new sn6(xvbVar, wvb.p, sn6.h);
            }
            this.o = sn6Var2;
        } else {
            wvb wvbVar = this.m;
            xvbVar.n(0, wvbVar);
            long j2 = wvbVar.k;
            Object obj2 = wvbVar.a;
            rn6 rn6Var3 = this.p;
            uvb uvbVar = this.n;
            if (rn6Var3 != null) {
                long j3 = rn6Var3.b;
                this.o.g(rn6Var3.a.a, uvbVar);
                long j4 = uvbVar.e + j3;
                this.o.m(0, wvbVar, 0L);
                if (j4 != wvbVar.k) {
                    j = j4;
                    Pair i = xvbVar.i(wvbVar, uvbVar, 0, j);
                    Object obj3 = i.first;
                    long longValue = ((Long) i.second).longValue();
                    if (this.s) {
                        sn6Var = new sn6(xvbVar, obj2, obj3);
                    } else {
                        sn6 sn6Var5 = this.o;
                        sn6Var = new sn6(xvbVar, sn6Var5.f, sn6Var5.g);
                    }
                    this.o = sn6Var;
                    rn6Var = this.p;
                    if (rn6Var != null && D(longValue)) {
                        a27 a27Var = rn6Var.a;
                        obj = a27Var.a;
                        if (this.o.g != null && obj.equals(sn6.h)) {
                            obj = this.o.g;
                        }
                        a = a27Var.a(obj);
                        this.s = true;
                        this.r = true;
                        n(this.o);
                        if (a != null) {
                            rn6 rn6Var4 = this.p;
                            rn6Var4.getClass();
                            rn6Var4.b(a);
                            return;
                        }
                        return;
                    }
                }
            }
            j = j2;
            Pair i2 = xvbVar.i(wvbVar, uvbVar, 0, j);
            Object obj32 = i2.first;
            long longValue2 = ((Long) i2.second).longValue();
            if (this.s) {
            }
            this.o = sn6Var;
            rn6Var = this.p;
            if (rn6Var != null) {
                a27 a27Var2 = rn6Var.a;
                obj = a27Var2.a;
                if (this.o.g != null) {
                    obj = this.o.g;
                }
                a = a27Var2.a(obj);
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

    @Override // y7d
    public final void B() {
        if (this.l) {
            return;
        }
        this.q = true;
        y(null, this.k);
    }

    @Override // rg0
    /* renamed from: C, reason: merged with bridge method [inline-methods] */
    public final rn6 c(a27 a27Var, wz6 wz6Var, long j) {
        rn6 rn6Var = new rn6(a27Var, wz6Var, j);
        u0f.p(rn6Var.d == null);
        rg0 rg0Var = this.k;
        rn6Var.d = rg0Var;
        if (!this.r) {
            this.p = rn6Var;
            if (!this.q) {
                this.q = true;
                y(null, rg0Var);
            }
            return rn6Var;
        }
        Object obj = a27Var.a;
        if (this.o.g != null && obj.equals(sn6.h)) {
            obj = this.o.g;
        }
        rn6Var.b(a27Var.a(obj));
        return rn6Var;
    }

    public final boolean D(long j) {
        rn6 rn6Var = this.p;
        int b = this.o.b(rn6Var.a.a);
        if (b == -1) {
            return false;
        }
        sn6 sn6Var = this.o;
        uvb uvbVar = this.n;
        sn6Var.f(b, uvbVar, false);
        long j2 = uvbVar.d;
        if (j2 != -9223372036854775807L && j >= j2) {
            j = Math.max(0L, j2 - 1);
        }
        rn6Var.h = j;
        return true;
    }

    @Override // y7d, rg0
    public final boolean a(lv6 lv6Var) {
        return this.k.a(lv6Var);
    }

    @Override // rg0
    public final void o(ew6 ew6Var) {
        rn6 rn6Var = (rn6) ew6Var;
        if (rn6Var.e != null) {
            rg0 rg0Var = rn6Var.d;
            rg0Var.getClass();
            rg0Var.o(rn6Var.e);
        }
        if (ew6Var == this.p) {
            this.p = null;
        }
    }

    @Override // mr2, rg0
    public final void q() {
        this.r = false;
        this.q = false;
        super.q();
    }

    @Override // y7d, rg0
    public final void t(lv6 lv6Var) {
        if (this.s) {
            sn6 sn6Var = this.o;
            xvb xvbVar = sn6Var.e;
            this.o = new sn6(xvbVar instanceof iwb ? new iwb(((iwb) xvbVar).e, lv6Var) : new iwb(xvbVar, lv6Var), sn6Var.f, sn6Var.g);
        } else {
            this.o = new sn6(new tn6(lv6Var), wvb.p, sn6.h);
        }
        this.k.t(lv6Var);
    }

    @Override // y7d
    public final a27 z(a27 a27Var) {
        Object obj = a27Var.a;
        Object obj2 = this.o.g;
        if (obj2 != null && obj2.equals(obj)) {
            obj = sn6.h;
        }
        return a27Var.a(obj);
    }
}
