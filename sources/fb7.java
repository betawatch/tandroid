// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class fb7 extends qub {
    public final /* synthetic */ lb7 w0;

    public fb7(lb7 lb7Var) {
        this.w0 = lb7Var;
        this.g0 = lb7Var.d0.G;
    }

    @Override // bvb
    public final void H(int i, int i2, pa7 pa7Var) {
        zv1 zv1Var;
        pa7 pa7Var2;
        lb7 lb7Var = this.w0;
        fb7 fb7Var = lb7Var.e;
        int i3 = fb7Var.v - fb7Var.u;
        rb7 rb7Var = lb7Var.d0;
        if (i3 > xi7.s1(rb7Var.x).n4.Y1.f()) {
            lb7Var.f();
            return;
        }
        ta7 ta7Var = rb7Var.d;
        ta7Var.e = fb7Var.u;
        ta7Var.f = fb7Var.v;
        pa7 a = lb7Var.a(pa7Var);
        if (a != null && ((zv1Var = rb7Var.d.d) == null || zv1Var.m || (pa7Var2 = zv1Var.a) == null || pa7Var2.f1() != a.f1())) {
            rb7Var.d.d = zv1.b(i, i2, a);
        }
        rb7Var.b();
        rb7Var.a(true);
    }

    @Override // bvb
    public final boolean a() {
        pa7 a;
        TLRPC.Message message;
        lb7 lb7Var = this.w0;
        if (lb7Var.a == 0 && (a = lb7Var.a(null)) != null && (message = a.k) != null && message.rich_message != null) {
            return false;
        }
        ta7 ta7Var = lb7Var.d0.d;
        return ta7Var == null || !ta7Var.s;
    }

    @Override // bvb
    public final boolean d() {
        pa7 a;
        TLRPC.Message message;
        lb7 lb7Var = this.w0;
        int i = lb7Var.a;
        if (i != 0 || lb7Var.d0.d.i) {
            return false;
        }
        return i != 0 || (a = lb7Var.a(null)) == null || (message = a.k) == null || message.rich_message == null || ft9.c(lb7Var.a(null));
    }

    @Override // bvb
    public final iwb p() {
        return this.g0;
    }

    @Override // qub, bvb
    public final void v() {
        super.v();
        cv cvVar = this.w0.f;
        if (cvVar != null) {
            cvVar.invalidate();
        }
    }

    @Override // bvb
    public final boolean y(pa7 pa7Var) {
        lb7 lb7Var = this.w0;
        return lb7Var.a == 0 && !lb7Var.d0.d.i && w();
    }
}
