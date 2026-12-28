// default package

import android.app.Activity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class eu7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gu7 b;
    public final /* synthetic */ long c;

    public /* synthetic */ eu7(gu7 gu7Var, long j, byte b) {
        this.a = b;
        this.b = gu7Var;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.c;
        gu7 gu7Var = this.b;
        switch (b) {
            case 0:
                gu7Var.a.presentFragment(yv1.ra(j));
                break;
            case 1:
                gu7Var.a.presentFragment(ProfileActivity.m3(j));
                break;
            default:
                st7 st7Var = gu7Var.a;
                Activity parentActivity = st7Var.getParentActivity();
                int i = aje.oj;
                wie wieVar = gu7Var.b;
                n41 v = u41.v(parentActivity, st7Var, null, 1, this.c, 1, aje.u0(i, wieVar), aje.u0(aje.qj, wieVar), 5000, true, null);
                v.k = true;
                v.k(true);
                break;
        }
    }
}
