// default package

import android.os.Bundle;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final /* synthetic */ class kq2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tq2 b;

    public /* synthetic */ kq2(tq2 tq2Var, byte b) {
        this.a = b;
        this.b = tq2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        tq2 tq2Var = this.b;
        switch (b) {
            case 0:
                tq2Var.t1.d.i3.g1(1, tq2Var.N1.b);
                tq2Var.k1.a(false, true);
                tq2Var.s0 = true;
                iv4 iv4Var = tq2Var.w1;
                nm.x1(iv4Var.r);
                iv4Var.r.clearFocus();
                break;
            case 1:
                tq2Var.v1.d.i3.g1(1, tq2Var.N1.b);
                tq2Var.l1.a(false, true);
                tq2Var.s0 = true;
                iv4 iv4Var2 = tq2Var.x1;
                nm.x1(iv4Var2.r);
                iv4Var2.r.clearFocus();
                break;
            default:
                Bundle bundle = new Bundle();
                bundle.putLong("community_id", tq2Var.n1);
                tq2Var.s1.presentFragment(new tp2(bundle));
                tq2Var.dismiss();
                break;
        }
    }
}
