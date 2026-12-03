// default package

import android.os.Bundle;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final /* synthetic */ class dq2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nq2 b;

    public /* synthetic */ dq2(nq2 nq2Var, byte b) {
        this.a = b;
        this.b = nq2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        nq2 nq2Var = this.b;
        switch (b) {
            case 0:
                nq2Var.q1.d.f3.g1(1, nq2Var.K1.b);
                nq2Var.h1.a(false, true);
                nq2Var.p0 = true;
                it4 it4Var = nq2Var.t1;
                ol.u1(it4Var.r);
                it4Var.r.clearFocus();
                break;
            case 1:
                nq2Var.s1.d.f3.g1(1, nq2Var.K1.b);
                nq2Var.i1.a(false, true);
                nq2Var.p0 = true;
                it4 it4Var2 = nq2Var.u1;
                ol.u1(it4Var2.r);
                it4Var2.r.clearFocus();
                break;
            default:
                Bundle bundle = new Bundle();
                bundle.putLong("community_id", nq2Var.k1);
                nq2Var.p1.presentFragment(new np2(bundle));
                nq2Var.dismiss();
                break;
        }
    }
}
