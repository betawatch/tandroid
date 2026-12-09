// default package

import android.os.Bundle;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nq2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xq2 b;

    public /* synthetic */ nq2(xq2 xq2Var, byte b) {
        this.a = b;
        this.b = xq2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        xq2 xq2Var = this.b;
        switch (b) {
            case 0:
                xq2Var.q1.d.g3.g1(1, xq2Var.K1.b);
                xq2Var.h1.a(false, true);
                xq2Var.p0 = true;
                bu4 bu4Var = xq2Var.t1;
                bm.w1(bu4Var.r);
                bu4Var.r.clearFocus();
                break;
            case 1:
                xq2Var.s1.d.g3.g1(1, xq2Var.K1.b);
                xq2Var.i1.a(false, true);
                xq2Var.p0 = true;
                bu4 bu4Var2 = xq2Var.u1;
                bm.w1(bu4Var2.r);
                bu4Var2.r.clearFocus();
                break;
            default:
                Bundle bundle = new Bundle();
                bundle.putLong("community_id", xq2Var.k1);
                xq2Var.p1.presentFragment(new xp2(bundle));
                xq2Var.dismiss();
                break;
        }
    }
}
