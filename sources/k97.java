// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class k97 extends asb {
    public final /* synthetic */ q97 w0;

    public k97(q97 q97Var) {
        this.w0 = q97Var;
        this.g0 = q97Var.d0.G;
    }

    @Override // lsb
    public final void H(int i, int i2, u87 u87Var) {
        rv1 rv1Var;
        u87 u87Var2;
        q97 q97Var = this.w0;
        k97 k97Var = q97Var.e;
        int i3 = k97Var.v - k97Var.u;
        w97 w97Var = q97Var.d0;
        if (i3 > ah7.s1(w97Var.x).n4.X1.f()) {
            q97Var.f();
            return;
        }
        y87 y87Var = w97Var.d;
        y87Var.e = k97Var.u;
        y87Var.f = k97Var.v;
        u87 a = q97Var.a(u87Var);
        if (a != null && ((rv1Var = w97Var.d.d) == null || rv1Var.m || (u87Var2 = rv1Var.a) == null || u87Var2.f1() != a.f1())) {
            w97Var.d.d = rv1.b(i, i2, a);
        }
        w97Var.b();
        w97Var.a(true);
    }

    @Override // lsb
    public final boolean a() {
        u87 a;
        TLRPC.Message message;
        q97 q97Var = this.w0;
        if (q97Var.a == 0 && (a = q97Var.a(null)) != null && (message = a.k) != null && message.rich_message != null) {
            return false;
        }
        y87 y87Var = q97Var.d0.d;
        return y87Var == null || !y87Var.s;
    }

    @Override // lsb
    public final boolean d() {
        u87 a;
        TLRPC.Message message;
        q97 q97Var = this.w0;
        int i = q97Var.a;
        if (i != 0 || q97Var.d0.d.i) {
            return false;
        }
        return i != 0 || (a = q97Var.a(null)) == null || (message = a.k) == null || message.rich_message == null || vq9.c(q97Var.a(null));
    }

    @Override // lsb
    public final stb p() {
        return this.g0;
    }

    @Override // asb, lsb
    public final void v() {
        super.v();
        su suVar = this.w0.f;
        if (suVar != null) {
            suVar.invalidate();
        }
    }

    @Override // lsb
    public final boolean y(u87 u87Var) {
        q97 q97Var = this.w0;
        return q97Var.a == 0 && !q97Var.d0.d.i && w();
    }
}
