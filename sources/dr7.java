// default package

import android.app.Activity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dr7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fr7 b;
    public final /* synthetic */ long c;

    public /* synthetic */ dr7(fr7 fr7Var, long j, byte b) {
        this.a = b;
        this.b = fr7Var;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.c;
        fr7 fr7Var = this.b;
        switch (b) {
            case 0:
                fr7Var.a.presentFragment(bw1.ga(j));
                break;
            case 1:
                fr7Var.a.presentFragment(ProfileActivity.Q2(j));
                break;
            default:
                wq7 wq7Var = fr7Var.a;
                Activity parentActivity = wq7Var.getParentActivity();
                int i = wtb.wj;
                rtb rtbVar = fr7Var.b;
                t31 v = b41.v(parentActivity, wq7Var, null, 1, this.c, 1, wtb.v0(i, rtbVar), wtb.v0(wtb.yj, rtbVar), 5000, true, null);
                v.k = true;
                v.k(true);
                break;
        }
    }
}
