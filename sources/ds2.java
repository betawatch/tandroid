// default package

import android.os.Bundle;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ds2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ns2 b;

    public /* synthetic */ ds2(ns2 ns2Var, byte b) {
        this.a = b;
        this.b = ns2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ns2 ns2Var = this.b;
        switch (b) {
            case 0:
                ns2Var.t1.d.j3.g1(1, ns2Var.N1.b);
                ns2Var.k1.a(false, true);
                ns2Var.s0 = true;
                ky4 ky4Var = ns2Var.w1;
                cm.w1(ky4Var.r);
                ky4Var.r.clearFocus();
                break;
            case 1:
                ns2Var.v1.d.j3.g1(1, ns2Var.N1.b);
                ns2Var.l1.a(false, true);
                ns2Var.s0 = true;
                ky4 ky4Var2 = ns2Var.x1;
                cm.w1(ky4Var2.r);
                ky4Var2.r.clearFocus();
                break;
            default:
                Bundle bundle = new Bundle();
                bundle.putLong("community_id", ns2Var.n1);
                ns2Var.s1.presentFragment(new nr2(bundle));
                ns2Var.dismiss();
                break;
        }
    }
}
