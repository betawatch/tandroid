// default package

import android.app.Activity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
                gr7Var.a.presentFragment(bw1.ga(j));
                break;
            case 1:
                gr7Var.a.presentFragment(ProfileActivity.Q2(j));
                break;
            default:
                xq7 xq7Var = gr7Var.a;
                Activity parentActivity = xq7Var.getParentActivity();
                int i = xtb.wj;
                stb stbVar = gr7Var.b;
                t31 v = b41.v(parentActivity, xq7Var, null, 1, this.c, 1, xtb.v0(i, stbVar), xtb.v0(xtb.yj, stbVar), 5000, true, null);
                v.k = true;
                v.k(true);
                break;
        }
    }
}
