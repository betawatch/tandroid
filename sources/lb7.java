// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class lb7 extends dhe {
    public final /* synthetic */ qb7 w0;

    public lb7(qb7 qb7Var) {
        this.w0 = qb7Var;
        this.g0 = qb7Var.g0.J;
    }

    @Override // ohe
    public final void H(int i, int i2, xa7 xa7Var) {
        pv1 pv1Var;
        xa7 xa7Var2;
        qb7 qb7Var = this.w0;
        lb7 lb7Var = qb7Var.e;
        int i3 = lb7Var.v - lb7Var.u;
        wb7 wb7Var = qb7Var.g0;
        if (i3 > gj7.w1(wb7Var.x).r4.d2.f()) {
            qb7Var.f();
            return;
        }
        bb7 bb7Var = wb7Var.d;
        bb7Var.e = lb7Var.u;
        bb7Var.f = lb7Var.v;
        xa7 a = qb7Var.a(xa7Var);
        if (a != null && ((pv1Var = wb7Var.d.d) == null || pv1Var.m || (xa7Var2 = pv1Var.a) == null || xa7Var2.j1() != a.j1())) {
            wb7Var.d.d = pv1.b(i, i2, a);
        }
        wb7Var.b();
        wb7Var.a(true);
    }

    @Override // ohe
    public final boolean a() {
        xa7 a;
        TLRPC.Message message;
        qb7 qb7Var = this.w0;
        if (qb7Var.a == 0 && (a = qb7Var.a(null)) != null && (message = a.k) != null && message.rich_message != null) {
            return false;
        }
        bb7 bb7Var = qb7Var.g0.d;
        return bb7Var == null || !bb7Var.s;
    }

    @Override // ohe
    public final boolean d() {
        xa7 a;
        TLRPC.Message message;
        qb7 qb7Var = this.w0;
        int i = qb7Var.a;
        if (i != 0 || qb7Var.g0.d.i) {
            return false;
        }
        return i != 0 || (a = qb7Var.a(null)) == null || (message = a.k) == null || message.rich_message == null || jt9.c(qb7Var.a(null));
    }

    @Override // ohe
    public final wie p() {
        return this.g0;
    }

    @Override // dhe, ohe
    public final void v() {
        super.v();
        ov ovVar = this.w0.f;
        if (ovVar != null) {
            ovVar.invalidate();
        }
    }

    @Override // ohe
    public final boolean y(xa7 xa7Var) {
        qb7 qb7Var = this.w0;
        return qb7Var.a == 0 && !qb7Var.g0.d.i && w();
    }
}
