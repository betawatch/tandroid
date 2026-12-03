// default package

import android.os.Bundle;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
                jt4 jt4Var = nq2Var.t1;
                ol.u1(jt4Var.r);
                jt4Var.r.clearFocus();
                break;
            case 1:
                nq2Var.s1.d.f3.g1(1, nq2Var.K1.b);
                nq2Var.i1.a(false, true);
                nq2Var.p0 = true;
                jt4 jt4Var2 = nq2Var.u1;
                ol.u1(jt4Var2.r);
                jt4Var2.r.clearFocus();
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
