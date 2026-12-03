// default package

import android.util.Pair;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class kp6 extends aad {
    public final boolean l;
    public final vxb m;
    public final txb n;
    public ip6 o;
    public hp6 p;
    public boolean q;
    public boolean r;
    public boolean s;

    public kp6(ph0 ph0Var, boolean z) {
        super(ph0Var);
        this.l = z && ph0Var.j();
        this.m = new vxb();
        this.n = new txb();
        wxb h = ph0Var.h();
        if (h == null) {
            this.o = new ip6(new jp6(ph0Var.i()), vxb.p, ip6.h);
        } else {
            this.o = new ip6(h, null, null);
            this.s = true;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x00c9  */
    @Override // aad
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A(wxb wxbVar) {
        long j;
        ip6 ip6Var;
        hp6 hp6Var;
        Object obj;
        r37 a;
        ip6 ip6Var2;
        if (this.r) {
            ip6 ip6Var3 = this.o;
            this.o = new ip6(wxbVar, ip6Var3.f, ip6Var3.g);
            hp6 hp6Var2 = this.p;
            if (hp6Var2 != null) {
                D(hp6Var2.h);
            }
        } else if (wxbVar.p()) {
            if (this.s) {
                ip6 ip6Var4 = this.o;
                ip6Var2 = new ip6(wxbVar, ip6Var4.f, ip6Var4.g);
            } else {
                ip6Var2 = new ip6(wxbVar, vxb.p, ip6.h);
            }
            this.o = ip6Var2;
        } else {
            vxb vxbVar = this.m;
            wxbVar.n(0, vxbVar);
            long j2 = vxbVar.k;
            Object obj2 = vxbVar.a;
            hp6 hp6Var3 = this.p;
            txb txbVar = this.n;
            if (hp6Var3 != null) {
                long j3 = hp6Var3.b;
                this.o.g(hp6Var3.a.a, txbVar);
                long j4 = txbVar.e + j3;
                this.o.m(0, vxbVar, 0L);
                if (j4 != vxbVar.k) {
                    j = j4;
                    Pair i = wxbVar.i(vxbVar, txbVar, 0, j);
                    Object obj3 = i.first;
                    long longValue = ((Long) i.second).longValue();
                    if (this.s) {
                        ip6Var = new ip6(wxbVar, obj2, obj3);
                    } else {
                        ip6 ip6Var5 = this.o;
                        ip6Var = new ip6(wxbVar, ip6Var5.f, ip6Var5.g);
                    }
                    this.o = ip6Var;
                    hp6Var = this.p;
                    if (hp6Var != null && D(longValue)) {
                        r37 r37Var = hp6Var.a;
                        obj = r37Var.a;
                        if (this.o.g != null && obj.equals(ip6.h)) {
                            obj = this.o.g;
                        }
                        a = r37Var.a(obj);
                        this.s = true;
                        this.r = true;
                        n(this.o);
                        if (a != null) {
                            hp6 hp6Var4 = this.p;
                            hp6Var4.getClass();
                            hp6Var4.b(a);
                            return;
                        }
                        return;
                    }
                }
            }
            j = j2;
            Pair i2 = wxbVar.i(vxbVar, txbVar, 0, j);
            Object obj32 = i2.first;
            long longValue2 = ((Long) i2.second).longValue();
            if (this.s) {
            }
            this.o = ip6Var;
            hp6Var = this.p;
            if (hp6Var != null) {
                r37 r37Var2 = hp6Var.a;
                obj = r37Var2.a;
                if (this.o.g != null) {
                    obj = this.o.g;
                }
                a = r37Var2.a(obj);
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

    @Override // aad
    public final void B() {
        if (this.l) {
            return;
        }
        this.q = true;
        y(null, this.k);
    }

    @Override // ph0
    /* renamed from: C, reason: merged with bridge method [inline-methods] */
    public final hp6 c(r37 r37Var, n17 n17Var, long j) {
        hp6 hp6Var = new hp6(r37Var, n17Var, j);
        v2f.p(hp6Var.d == null);
        ph0 ph0Var = this.k;
        hp6Var.d = ph0Var;
        if (!this.r) {
            this.p = hp6Var;
            if (!this.q) {
                this.q = true;
                y(null, ph0Var);
            }
            return hp6Var;
        }
        Object obj = r37Var.a;
        if (this.o.g != null && obj.equals(ip6.h)) {
            obj = this.o.g;
        }
        hp6Var.b(r37Var.a(obj));
        return hp6Var;
    }

    public final boolean D(long j) {
        hp6 hp6Var = this.p;
        int b = this.o.b(hp6Var.a.a);
        if (b == -1) {
            return false;
        }
        ip6 ip6Var = this.o;
        txb txbVar = this.n;
        ip6Var.f(b, txbVar, false);
        long j2 = txbVar.d;
        if (j2 != -9223372036854775807L && j >= j2) {
            j = Math.max(0L, j2 - 1);
        }
        hp6Var.h = j;
        return true;
    }

    @Override // aad, ph0
    public final boolean a(bx6 bx6Var) {
        return this.k.a(bx6Var);
    }

    @Override // ph0
    public final void o(tx6 tx6Var) {
        hp6 hp6Var = (hp6) tx6Var;
        if (hp6Var.e != null) {
            ph0 ph0Var = hp6Var.d;
            ph0Var.getClass();
            ph0Var.o(hp6Var.e);
        }
        if (tx6Var == this.p) {
            this.p = null;
        }
    }

    @Override // xs2, ph0
    public final void q() {
        this.r = false;
        this.q = false;
        super.q();
    }

    @Override // aad, ph0
    public final void t(bx6 bx6Var) {
        if (this.s) {
            ip6 ip6Var = this.o;
            wxb wxbVar = ip6Var.e;
            this.o = new ip6(wxbVar instanceof iyb ? new iyb(((iyb) wxbVar).e, bx6Var) : new iyb(wxbVar, bx6Var), ip6Var.f, ip6Var.g);
        } else {
            this.o = new ip6(new jp6(bx6Var), vxb.p, ip6.h);
        }
        this.k.t(bx6Var);
    }

    @Override // aad
    public final r37 z(r37 r37Var) {
        Object obj = r37Var.a;
        Object obj2 = this.o.g;
        if (obj2 != null && obj2.equals(obj)) {
            obj = ip6.h;
        }
        return r37Var.a(obj);
    }
}
