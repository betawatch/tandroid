// default package

import android.os.Bundle;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class mq2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wq2 b;

    public /* synthetic */ mq2(wq2 wq2Var, byte b) {
        this.a = b;
        this.b = wq2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        wq2 wq2Var = this.b;
        switch (b) {
            case 0:
                wq2Var.q1.d.g3.g1(1, wq2Var.K1.b);
                wq2Var.h1.a(false, true);
                wq2Var.p0 = true;
                zt4 zt4Var = wq2Var.t1;
                am.w1(zt4Var.r);
                zt4Var.r.clearFocus();
                break;
            case 1:
                wq2Var.s1.d.g3.g1(1, wq2Var.K1.b);
                wq2Var.i1.a(false, true);
                wq2Var.p0 = true;
                zt4 zt4Var2 = wq2Var.u1;
                am.w1(zt4Var2.r);
                zt4Var2.r.clearFocus();
                break;
            default:
                Bundle bundle = new Bundle();
                bundle.putLong("community_id", wq2Var.k1);
                wq2Var.p1.presentFragment(new wp2(bundle));
                wq2Var.dismiss();
                break;
        }
    }
}
