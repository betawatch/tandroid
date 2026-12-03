// default package

import android.app.Activity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class er7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gr7 b;
    public final /* synthetic */ long c;

    public /* synthetic */ er7(gr7 gr7Var, long j, byte b) {
        this.a = b;
        this.b = gr7Var;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.c;
        gr7 gr7Var = this.b;
        switch (b) {
            case 0:
                gr7Var.a.presentFragment(cw1.ga(j));
                break;
            case 1:
                gr7Var.a.presentFragment(ProfileActivity.Q2(j));
                break;
            default:
                xq7 xq7Var = gr7Var.a;
                Activity parentActivity = xq7Var.getParentActivity();
                int i = wtb.wj;
                stb stbVar = gr7Var.b;
                u31 v = c41.v(parentActivity, xq7Var, null, 1, this.c, 1, wtb.v0(i, stbVar), wtb.v0(wtb.yj, stbVar), 5000, true, null);
                v.k = true;
                v.k(true);
                break;
        }
    }
}
