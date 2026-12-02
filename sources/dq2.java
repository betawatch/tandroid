// default package

import android.os.Bundle;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
