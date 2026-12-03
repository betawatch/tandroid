// default package

import android.util.Pair;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class mp6 extends aad {
    public final boolean l;
    public final vxb m;
    public final txb n;
    public kp6 o;
    public jp6 p;
    public boolean q;
    public boolean r;
    public boolean s;

    public mp6(qh0 qh0Var, boolean z) {
        super(qh0Var);
        this.l = z && qh0Var.j();
        this.m = new vxb();
        this.n = new txb();
        wxb h = qh0Var.h();
        if (h == null) {
            this.o = new kp6(new lp6(qh0Var.i()), vxb.p, kp6.h);
        } else {
            this.o = new kp6(h, null, null);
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
        kp6 kp6Var;
        jp6 jp6Var;
        Object obj;
        t37 a;
        kp6 kp6Var2;
        if (this.r) {
            kp6 kp6Var3 = this.o;
            this.o = new kp6(wxbVar, kp6Var3.f, kp6Var3.g);
            jp6 jp6Var2 = this.p;
            if (jp6Var2 != null) {
                D(jp6Var2.h);
            }
        } else if (wxbVar.p()) {
            if (this.s) {
                kp6 kp6Var4 = this.o;
                kp6Var2 = new kp6(wxbVar, kp6Var4.f, kp6Var4.g);
            } else {
                kp6Var2 = new kp6(wxbVar, vxb.p, kp6.h);
            }
            this.o = kp6Var2;
        } else {
            vxb vxbVar = this.m;
            wxbVar.n(0, vxbVar);
            long j2 = vxbVar.k;
            Object obj2 = vxbVar.a;
            jp6 jp6Var3 = this.p;
            txb txbVar = this.n;
            if (jp6Var3 != null) {
                long j3 = jp6Var3.b;
                this.o.g(jp6Var3.a.a, txbVar);
                long j4 = txbVar.e + j3;
                this.o.m(0, vxbVar, 0L);
                if (j4 != vxbVar.k) {
                    j = j4;
                    Pair i = wxbVar.i(vxbVar, txbVar, 0, j);
                    Object obj3 = i.first;
                    long longValue = ((Long) i.second).longValue();
                    if (this.s) {
                        kp6Var = new kp6(wxbVar, obj2, obj3);
                    } else {
                        kp6 kp6Var5 = this.o;
                        kp6Var = new kp6(wxbVar, kp6Var5.f, kp6Var5.g);
                    }
                    this.o = kp6Var;
                    jp6Var = this.p;
                    if (jp6Var != null && D(longValue)) {
                        t37 t37Var = jp6Var.a;
                        obj = t37Var.a;
                        if (this.o.g != null && obj.equals(kp6.h)) {
                            obj = this.o.g;
                        }
                        a = t37Var.a(obj);
                        this.s = true;
                        this.r = true;
                        n(this.o);
                        if (a != null) {
                            jp6 jp6Var4 = this.p;
                            jp6Var4.getClass();
                            jp6Var4.b(a);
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
            this.o = kp6Var;
            jp6Var = this.p;
            if (jp6Var != null) {
                t37 t37Var2 = jp6Var.a;
                obj = t37Var2.a;
                if (this.o.g != null) {
                    obj = this.o.g;
                }
                a = t37Var2.a(obj);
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

    @Override // qh0
    /* renamed from: C, reason: merged with bridge method [inline-methods] */
    public final jp6 c(t37 t37Var, p17 p17Var, long j) {
        jp6 jp6Var = new jp6(t37Var, p17Var, j);
        v2f.p(jp6Var.d == null);
        qh0 qh0Var = this.k;
        jp6Var.d = qh0Var;
        if (!this.r) {
            this.p = jp6Var;
            if (!this.q) {
                this.q = true;
                y(null, qh0Var);
            }
            return jp6Var;
        }
        Object obj = t37Var.a;
        if (this.o.g != null && obj.equals(kp6.h)) {
            obj = this.o.g;
        }
        jp6Var.b(t37Var.a(obj));
        return jp6Var;
    }

    public final boolean D(long j) {
        jp6 jp6Var = this.p;
        int b = this.o.b(jp6Var.a.a);
        if (b == -1) {
            return false;
        }
        kp6 kp6Var = this.o;
        txb txbVar = this.n;
        kp6Var.f(b, txbVar, false);
        long j2 = txbVar.d;
        if (j2 != -9223372036854775807L && j >= j2) {
            j = Math.max(0L, j2 - 1);
        }
        jp6Var.h = j;
        return true;
    }

    @Override // aad, qh0
    public final boolean a(dx6 dx6Var) {
        return this.k.a(dx6Var);
    }

    @Override // qh0
    public final void o(vx6 vx6Var) {
        jp6 jp6Var = (jp6) vx6Var;
        if (jp6Var.e != null) {
            qh0 qh0Var = jp6Var.d;
            qh0Var.getClass();
            qh0Var.o(jp6Var.e);
        }
        if (vx6Var == this.p) {
            this.p = null;
        }
    }

    @Override // ys2, qh0
    public final void q() {
        this.r = false;
        this.q = false;
        super.q();
    }

    @Override // aad, qh0
    public final void t(dx6 dx6Var) {
        if (this.s) {
            kp6 kp6Var = this.o;
            wxb wxbVar = kp6Var.e;
            this.o = new kp6(wxbVar instanceof iyb ? new iyb(((iyb) wxbVar).e, dx6Var) : new iyb(wxbVar, dx6Var), kp6Var.f, kp6Var.g);
        } else {
            this.o = new kp6(new lp6(dx6Var), vxb.p, kp6.h);
        }
        this.k.t(dx6Var);
    }

    @Override // aad
    public final t37 z(t37 t37Var) {
        Object obj = t37Var.a;
        Object obj2 = this.o.g;
        if (obj2 != null && obj2.equals(obj)) {
            obj = kp6.h;
        }
        return t37Var.a(obj);
    }
}
