// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class rc7 extends zje {
    public final /* synthetic */ wc7 w0;

    public rc7(wc7 wc7Var) {
        this.w0 = wc7Var;
        this.g0 = wc7Var.g0.J;
    }

    @Override // kke
    public final void H(int i, int i2, dc7 dc7Var) {
        pv1 pv1Var;
        dc7 dc7Var2;
        wc7 wc7Var = this.w0;
        rc7 rc7Var = wc7Var.e;
        int i3 = rc7Var.v - rc7Var.u;
        cd7 cd7Var = wc7Var.g0;
        if (i3 > mk7.w1(cd7Var.x).r4.f2.f()) {
            wc7Var.f();
            return;
        }
        hc7 hc7Var = cd7Var.d;
        hc7Var.e = rc7Var.u;
        hc7Var.f = rc7Var.v;
        dc7 a = wc7Var.a(dc7Var);
        if (a != null && ((pv1Var = cd7Var.d.d) == null || pv1Var.m || (dc7Var2 = pv1Var.a) == null || dc7Var2.j1() != a.j1())) {
            cd7Var.d.d = pv1.b(i, i2, a);
        }
        cd7Var.b();
        cd7Var.a(true);
    }

    @Override // kke
    public final boolean a() {
        dc7 a;
        TLRPC.Message message;
        wc7 wc7Var = this.w0;
        if (wc7Var.a == 0 && (a = wc7Var.a(null)) != null && (message = a.k) != null && message.rich_message != null) {
            return false;
        }
        hc7 hc7Var = wc7Var.g0.d;
        return hc7Var == null || !hc7Var.s;
    }

    @Override // kke
    public final boolean d() {
        dc7 a;
        TLRPC.Message message;
        wc7 wc7Var = this.w0;
        int i = wc7Var.a;
        if (i != 0 || wc7Var.g0.d.i) {
            return false;
        }
        return i != 0 || (a = wc7Var.a(null)) == null || (message = a.k) == null || message.rich_message == null || cv9.c(wc7Var.a(null));
    }

    @Override // kke
    public final ule p() {
        return this.g0;
    }

    @Override // zje, kke
    public final void v() {
        super.v();
        ov ovVar = this.w0.f;
        if (ovVar != null) {
            ovVar.invalidate();
        }
    }

    @Override // kke
    public final boolean y(dc7 dc7Var) {
        wc7 wc7Var = this.w0;
        return wc7Var.a == 0 && !wc7Var.g0.d.i && w();
    }
}
