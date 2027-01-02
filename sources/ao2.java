// default package

import android.os.Bundle;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final /* synthetic */ class ao2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jo2 b;

    public /* synthetic */ ao2(jo2 jo2Var, byte b) {
        this.a = b;
        this.b = jo2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        jo2 jo2Var = this.b;
        switch (b) {
            case 0:
                jo2Var.t1.d.i3.g1(1, jo2Var.N1.b);
                jo2Var.k1.a(false, true);
                jo2Var.s0 = true;
                br4 br4Var = jo2Var.w1;
                pm.x1(br4Var.r);
                br4Var.r.clearFocus();
                break;
            case 1:
                jo2Var.v1.d.i3.g1(1, jo2Var.N1.b);
                jo2Var.l1.a(false, true);
                jo2Var.s0 = true;
                br4 br4Var2 = jo2Var.x1;
                pm.x1(br4Var2.r);
                br4Var2.r.clearFocus();
                break;
            default:
                Bundle bundle = new Bundle();
                bundle.putLong("community_id", jo2Var.n1);
                jo2Var.s1.presentFragment(new kn2(bundle));
                jo2Var.dismiss();
                break;
        }
    }
}
