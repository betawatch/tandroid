// default package

import android.os.Bundle;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final /* synthetic */ class eq2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ oq2 b;

    public /* synthetic */ eq2(oq2 oq2Var, byte b) {
        this.a = b;
        this.b = oq2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        oq2 oq2Var = this.b;
        switch (b) {
            case 0:
                oq2Var.q1.d.f3.g1(1, oq2Var.K1.b);
                oq2Var.h1.a(false, true);
                oq2Var.p0 = true;
                st4 st4Var = oq2Var.t1;
                pl.v1(st4Var.r);
                st4Var.r.clearFocus();
                break;
            case 1:
                oq2Var.s1.d.f3.g1(1, oq2Var.K1.b);
                oq2Var.i1.a(false, true);
                oq2Var.p0 = true;
                st4 st4Var2 = oq2Var.u1;
                pl.v1(st4Var2.r);
                st4Var2.r.clearFocus();
                break;
            default:
                Bundle bundle = new Bundle();
                bundle.putLong("community_id", oq2Var.k1);
                oq2Var.p1.presentFragment(new op2(bundle));
                oq2Var.dismiss();
                break;
        }
    }
}
