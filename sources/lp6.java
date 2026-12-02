// default package

import android.util.Pair;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class lp6 extends bad {
    public final boolean l;
    public final wxb m;
    public final uxb n;
    public jp6 o;
    public ip6 p;
    public boolean q;
    public boolean r;
    public boolean s;

    public lp6(ph0 ph0Var, boolean z) {
        super(ph0Var);
        this.l = z && ph0Var.j();
        this.m = new wxb();
        this.n = new uxb();
        xxb h = ph0Var.h();
        if (h == null) {
            this.o = new jp6(new kp6(ph0Var.i()), wxb.p, jp6.h);
        } else {
            this.o = new jp6(h, null, null);
            this.s = true;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x00c9  */
    @Override // bad
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A(xxb xxbVar) {
        long j;
        jp6 jp6Var;
        ip6 ip6Var;
        Object obj;
        s37 a;
        jp6 jp6Var2;
        if (this.r) {
            jp6 jp6Var3 = this.o;
            this.o = new jp6(xxbVar, jp6Var3.f, jp6Var3.g);
            ip6 ip6Var2 = this.p;
            if (ip6Var2 != null) {
                D(ip6Var2.h);
            }
        } else if (xxbVar.p()) {
            if (this.s) {
                jp6 jp6Var4 = this.o;
                jp6Var2 = new jp6(xxbVar, jp6Var4.f, jp6Var4.g);
            } else {
                jp6Var2 = new jp6(xxbVar, wxb.p, jp6.h);
            }
            this.o = jp6Var2;
        } else {
            wxb wxbVar = this.m;
            xxbVar.n(0, wxbVar);
            long j2 = wxbVar.k;
            Object obj2 = wxbVar.a;
            ip6 ip6Var3 = this.p;
            uxb uxbVar = this.n;
            if (ip6Var3 != null) {
                long j3 = ip6Var3.b;
                this.o.g(ip6Var3.a.a, uxbVar);
                long j4 = uxbVar.e + j3;
                this.o.m(0, wxbVar, 0L);
                if (j4 != wxbVar.k) {
                    j = j4;
                    Pair i = xxbVar.i(wxbVar, uxbVar, 0, j);
                    Object obj3 = i.first;
                    long longValue = ((Long) i.second).longValue();
                    if (this.s) {
                        jp6Var = new jp6(xxbVar, obj2, obj3);
                    } else {
                        jp6 jp6Var5 = this.o;
                        jp6Var = new jp6(xxbVar, jp6Var5.f, jp6Var5.g);
                    }
                    this.o = jp6Var;
                    ip6Var = this.p;
                    if (ip6Var != null && D(longValue)) {
                        s37 s37Var = ip6Var.a;
                        obj = s37Var.a;
                        if (this.o.g != null && obj.equals(jp6.h)) {
                            obj = this.o.g;
                        }
                        a = s37Var.a(obj);
                        this.s = true;
                        this.r = true;
                        n(this.o);
                        if (a != null) {
                            ip6 ip6Var4 = this.p;
                            ip6Var4.getClass();
                            ip6Var4.b(a);
                            return;
                        }
                        return;
                    }
                }
            }
            j = j2;
            Pair i2 = xxbVar.i(wxbVar, uxbVar, 0, j);
            Object obj32 = i2.first;
            long longValue2 = ((Long) i2.second).longValue();
            if (this.s) {
            }
            this.o = jp6Var;
            ip6Var = this.p;
            if (ip6Var != null) {
                s37 s37Var2 = ip6Var.a;
                obj = s37Var2.a;
                if (this.o.g != null) {
                    obj = this.o.g;
                }
                a = s37Var2.a(obj);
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

    @Override // bad
    public final void B() {
        if (this.l) {
            return;
        }
        this.q = true;
        y(null, this.k);
    }

    @Override // ph0
    /* renamed from: C, reason: merged with bridge method [inline-methods] */
    public final ip6 c(s37 s37Var, o17 o17Var, long j) {
        ip6 ip6Var = new ip6(s37Var, o17Var, j);
        w2f.p(ip6Var.d == null);
        ph0 ph0Var = this.k;
        ip6Var.d = ph0Var;
        if (!this.r) {
            this.p = ip6Var;
            if (!this.q) {
                this.q = true;
                y(null, ph0Var);
            }
            return ip6Var;
        }
        Object obj = s37Var.a;
        if (this.o.g != null && obj.equals(jp6.h)) {
            obj = this.o.g;
        }
        ip6Var.b(s37Var.a(obj));
        return ip6Var;
    }

    public final boolean D(long j) {
        ip6 ip6Var = this.p;
        int b = this.o.b(ip6Var.a.a);
        if (b == -1) {
            return false;
        }
        jp6 jp6Var = this.o;
        uxb uxbVar = this.n;
        jp6Var.f(b, uxbVar, false);
        long j2 = uxbVar.d;
        if (j2 != -9223372036854775807L && j >= j2) {
            j = Math.max(0L, j2 - 1);
        }
        ip6Var.h = j;
        return true;
    }

    @Override // bad, ph0
    public final boolean a(cx6 cx6Var) {
        return this.k.a(cx6Var);
    }

    @Override // ph0
    public final void o(ux6 ux6Var) {
        ip6 ip6Var = (ip6) ux6Var;
        if (ip6Var.e != null) {
            ph0 ph0Var = ip6Var.d;
            ph0Var.getClass();
            ph0Var.o(ip6Var.e);
        }
        if (ux6Var == this.p) {
            this.p = null;
        }
    }

    @Override // xs2, ph0
    public final void q() {
        this.r = false;
        this.q = false;
        super.q();
    }

    @Override // bad, ph0
    public final void t(cx6 cx6Var) {
        if (this.s) {
            jp6 jp6Var = this.o;
            xxb xxbVar = jp6Var.e;
            this.o = new jp6(xxbVar instanceof jyb ? new jyb(((jyb) xxbVar).e, cx6Var) : new jyb(xxbVar, cx6Var), jp6Var.f, jp6Var.g);
        } else {
            this.o = new jp6(new kp6(cx6Var), wxb.p, jp6.h);
        }
        this.k.t(cx6Var);
    }

    @Override // bad
    public final s37 z(s37 s37Var) {
        Object obj = s37Var.a;
        Object obj2 = this.o.g;
        if (obj2 != null && obj2.equals(obj)) {
            obj = jp6.h;
        }
        return s37Var.a(obj);
    }
}
