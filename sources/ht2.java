// default package

import android.os.Bundle;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ht2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qt2 b;

    public /* synthetic */ ht2(qt2 qt2Var, byte b) {
        this.a = b;
        this.b = qt2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        qt2 qt2Var = this.b;
        switch (b) {
            case 0:
                qt2Var.t1.d.i3.g1(1, qt2Var.N1.b);
                qt2Var.k1.a(false, true);
                qt2Var.s0 = true;
                oz4 oz4Var = qt2Var.w1;
                cn.x1(oz4Var.r);
                oz4Var.r.clearFocus();
                break;
            case 1:
                qt2Var.v1.d.i3.g1(1, qt2Var.N1.b);
                qt2Var.l1.a(false, true);
                qt2Var.s0 = true;
                oz4 oz4Var2 = qt2Var.x1;
                cn.x1(oz4Var2.r);
                oz4Var2.r.clearFocus();
                break;
            default:
                Bundle bundle = new Bundle();
                bundle.putLong("community_id", qt2Var.n1);
                qt2Var.s1.presentFragment(new qs2(bundle));
                qt2Var.dismiss();
                break;
        }
    }
}
