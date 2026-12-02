// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class p87 extends hrb {
    public final /* synthetic */ v87 w0;

    public p87(v87 v87Var) {
        this.w0 = v87Var;
        this.g0 = v87Var.d0.G;
    }

    @Override // srb
    public final void H(int i, int i2, z77 z77Var) {
        dv1 dv1Var;
        z77 z77Var2;
        v87 v87Var = this.w0;
        p87 p87Var = v87Var.e;
        int i3 = p87Var.v - p87Var.u;
        b97 b97Var = v87Var.d0;
        if (i3 > fg7.s1(b97Var.x).l4.W1.f()) {
            v87Var.f();
            return;
        }
        d87 d87Var = b97Var.d;
        d87Var.e = p87Var.u;
        d87Var.f = p87Var.v;
        z77 a = v87Var.a(z77Var);
        if (a != null && ((dv1Var = b97Var.d.d) == null || dv1Var.m || (z77Var2 = dv1Var.a) == null || z77Var2.e1() != a.e1())) {
            b97Var.d.d = dv1.b(i, i2, a);
        }
        b97Var.b();
        b97Var.a(true);
    }

    @Override // srb
    public final boolean a() {
        z77 a;
        TLRPC.Message message;
        v87 v87Var = this.w0;
        if (v87Var.a == 0 && (a = v87Var.a(null)) != null && (message = a.k) != null && message.rich_message != null) {
            return false;
        }
        d87 d87Var = v87Var.d0.d;
        return d87Var == null || !d87Var.s;
    }

    @Override // srb
    public final boolean d() {
        z77 a;
        TLRPC.Message message;
        v87 v87Var = this.w0;
        int i = v87Var.a;
        if (i != 0 || v87Var.d0.d.i) {
            return false;
        }
        return i != 0 || (a = v87Var.a(null)) == null || (message = a.k) == null || message.rich_message == null || fq9.c(v87Var.a(null));
    }

    @Override // srb
    public final atb p() {
        return this.g0;
    }

    @Override // hrb, srb
    public final void v() {
        super.v();
        eu euVar = this.w0.f;
        if (euVar != null) {
            euVar.invalidate();
        }
    }

    @Override // srb
    public final boolean y(z77 z77Var) {
        v87 v87Var = this.w0;
        return v87Var.a == 0 && !v87Var.d0.d.i && w();
    }
}
