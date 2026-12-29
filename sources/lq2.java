// default package

import android.os.Bundle;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final /* synthetic */ class lq2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uq2 b;

    public /* synthetic */ lq2(uq2 uq2Var, byte b) {
        this.a = b;
        this.b = uq2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        uq2 uq2Var = this.b;
        switch (b) {
            case 0:
                uq2Var.t1.d.i3.g1(1, uq2Var.N1.b);
                uq2Var.k1.a(false, true);
                uq2Var.s0 = true;
                jv4 jv4Var = uq2Var.w1;
                nm.x1(jv4Var.r);
                jv4Var.r.clearFocus();
                break;
            case 1:
                uq2Var.v1.d.i3.g1(1, uq2Var.N1.b);
                uq2Var.l1.a(false, true);
                uq2Var.s0 = true;
                jv4 jv4Var2 = uq2Var.x1;
                nm.x1(jv4Var2.r);
                jv4Var2.r.clearFocus();
                break;
            default:
                Bundle bundle = new Bundle();
                bundle.putLong("community_id", uq2Var.n1);
                uq2Var.s1.presentFragment(new up2(bundle));
                uq2Var.dismiss();
                break;
        }
    }
}
