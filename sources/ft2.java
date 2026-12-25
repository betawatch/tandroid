// default package

import android.os.Bundle;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class ft2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ot2 b;

    public /* synthetic */ ft2(ot2 ot2Var, byte b) {
        this.a = b;
        this.b = ot2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ot2 ot2Var = this.b;
        switch (b) {
            case 0:
                ot2Var.t1.d.i3.g1(1, ot2Var.N1.b);
                ot2Var.k1.a(false, true);
                ot2Var.s0 = true;
                mz4 mz4Var = ot2Var.w1;
                cn.x1(mz4Var.r);
                mz4Var.r.clearFocus();
                break;
            case 1:
                ot2Var.v1.d.i3.g1(1, ot2Var.N1.b);
                ot2Var.l1.a(false, true);
                ot2Var.s0 = true;
                mz4 mz4Var2 = ot2Var.x1;
                cn.x1(mz4Var2.r);
                mz4Var2.r.clearFocus();
                break;
            default:
                Bundle bundle = new Bundle();
                bundle.putLong("community_id", ot2Var.n1);
                ot2Var.s1.presentFragment(new os2(bundle));
                ot2Var.dismiss();
                break;
        }
    }
}
