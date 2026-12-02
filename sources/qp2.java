// default package

import android.os.Bundle;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes3.dex */
public final /* synthetic */ class qp2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ aq2 b;

    public /* synthetic */ qp2(aq2 aq2Var, byte b) {
        this.a = b;
        this.b = aq2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        aq2 aq2Var = this.b;
        switch (b) {
            case 0:
                aq2Var.q1.d.f3.g1(1, aq2Var.K1.b);
                aq2Var.h1.a(false, true);
                aq2Var.p0 = true;
                ps4 ps4Var = aq2Var.t1;
                gl.u1(ps4Var.r);
                ps4Var.r.clearFocus();
                break;
            case 1:
                aq2Var.s1.d.f3.g1(1, aq2Var.K1.b);
                aq2Var.i1.a(false, true);
                aq2Var.p0 = true;
                ps4 ps4Var2 = aq2Var.u1;
                gl.u1(ps4Var2.r);
                ps4Var2.r.clearFocus();
                break;
            default:
                Bundle bundle = new Bundle();
                bundle.putLong("community_id", aq2Var.k1);
                aq2Var.p1.presentFragment(new ap2(bundle));
                aq2Var.dismiss();
                break;
        }
    }
}
