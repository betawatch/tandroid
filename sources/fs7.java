// default package

import android.app.Activity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class fs7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hs7 b;
    public final /* synthetic */ long c;

    public /* synthetic */ fs7(hs7 hs7Var, long j, byte b) {
        this.a = b;
        this.b = hs7Var;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.c;
        hs7 hs7Var = this.b;
        switch (b) {
            case 0:
                hs7Var.a.presentFragment(gw1.ga(j));
                break;
            case 1:
                hs7Var.a.presentFragment(ProfileActivity.a3(j));
                break;
            default:
                rr7 rr7Var = hs7Var.a;
                Activity parentActivity = rr7Var.getParentActivity();
                int i = svb.uj;
                nvb nvbVar = hs7Var.b;
                z31 v = h41.v(parentActivity, rr7Var, null, 1, this.c, 1, svb.w0(i, nvbVar), svb.w0(svb.wj, nvbVar), 5000, true, null);
                v.k = true;
                v.k(true);
                break;
        }
    }
}
