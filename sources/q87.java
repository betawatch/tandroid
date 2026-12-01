// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class q87 extends frb {
    public final /* synthetic */ w87 w0;

    public q87(w87 w87Var) {
        this.w0 = w87Var;
        this.g0 = w87Var.d0.G;
    }

    @Override // qrb
    public final void H(int i, int i2, a87 a87Var) {
        dv1 dv1Var;
        a87 a87Var2;
        w87 w87Var = this.w0;
        q87 q87Var = w87Var.e;
        int i3 = q87Var.v - q87Var.u;
        c97 c97Var = w87Var.d0;
        if (i3 > fg7.s1(c97Var.x).l4.W1.f()) {
            w87Var.f();
            return;
        }
        e87 e87Var = c97Var.d;
        e87Var.e = q87Var.u;
        e87Var.f = q87Var.v;
        a87 a = w87Var.a(a87Var);
        if (a != null && ((dv1Var = c97Var.d.d) == null || dv1Var.m || (a87Var2 = dv1Var.a) == null || a87Var2.e1() != a.e1())) {
            c97Var.d.d = dv1.b(i, i2, a);
        }
        c97Var.b();
        c97Var.a(true);
    }

    @Override // qrb
    public final boolean a() {
        a87 a;
        TLRPC.Message message;
        w87 w87Var = this.w0;
        if (w87Var.a == 0 && (a = w87Var.a(null)) != null && (message = a.k) != null && message.rich_message != null) {
            return false;
        }
        e87 e87Var = w87Var.d0.d;
        return e87Var == null || !e87Var.s;
    }

    @Override // qrb
    public final boolean d() {
        a87 a;
        TLRPC.Message message;
        w87 w87Var = this.w0;
        int i = w87Var.a;
        if (i != 0 || w87Var.d0.d.i) {
            return false;
        }
        return i != 0 || (a = w87Var.a(null)) == null || (message = a.k) == null || message.rich_message == null || dq9.c(w87Var.a(null));
    }

    @Override // qrb
    public final ysb p() {
        return this.g0;
    }

    @Override // frb, qrb
    public final void v() {
        super.v();
        eu euVar = this.w0.f;
        if (euVar != null) {
            euVar.invalidate();
        }
    }

    @Override // qrb
    public final boolean y(a87 a87Var) {
        w87 w87Var = this.w0;
        return w87Var.a == 0 && !w87Var.d0.d.i && w();
    }
}
