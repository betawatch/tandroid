// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class tb7 extends kwb {
    public final /* synthetic */ zb7 w0;

    public tb7(zb7 zb7Var) {
        this.w0 = zb7Var;
        this.g0 = zb7Var.d0.G;
    }

    @Override // vwb
    public final void H(int i, int i2, db7 db7Var) {
        vv1 vv1Var;
        db7 db7Var2;
        zb7 zb7Var = this.w0;
        tb7 tb7Var = zb7Var.e;
        int i3 = tb7Var.v - tb7Var.u;
        fc7 fc7Var = zb7Var.d0;
        if (i3 > oj7.s1(fc7Var.x).n4.W1.f()) {
            zb7Var.f();
            return;
        }
        hb7 hb7Var = fc7Var.d;
        hb7Var.e = tb7Var.u;
        hb7Var.f = tb7Var.v;
        db7 a = zb7Var.a(db7Var);
        if (a != null && ((vv1Var = fc7Var.d.d) == null || vv1Var.m || (db7Var2 = vv1Var.a) == null || db7Var2.f1() != a.f1())) {
            fc7Var.d.d = vv1.b(i, i2, a);
        }
        fc7Var.b();
        fc7Var.a(true);
    }

    @Override // vwb
    public final boolean a() {
        db7 a;
        TLRPC.Message message;
        zb7 zb7Var = this.w0;
        if (zb7Var.a == 0 && (a = zb7Var.a(null)) != null && (message = a.k) != null && message.rich_message != null) {
            return false;
        }
        hb7 hb7Var = zb7Var.d0.d;
        return hb7Var == null || !hb7Var.s;
    }

    @Override // vwb
    public final boolean d() {
        db7 a;
        TLRPC.Message message;
        zb7 zb7Var = this.w0;
        int i = zb7Var.a;
        if (i != 0 || zb7Var.d0.d.i) {
            return false;
        }
        return i != 0 || (a = zb7Var.a(null)) == null || (message = a.k) == null || message.rich_message == null || ku9.c(zb7Var.a(null));
    }

    @Override // vwb
    public final cyb p() {
        return this.g0;
    }

    @Override // kwb, vwb
    public final void v() {
        super.v();
        cv cvVar = this.w0.f;
        if (cvVar != null) {
            cvVar.invalidate();
        }
    }

    @Override // vwb
    public final boolean y(db7 db7Var) {
        zb7 zb7Var = this.w0;
        return zb7Var.a == 0 && !zb7Var.d0.d.i && w();
    }
}
