// default package

import android.app.Activity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fv7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hv7 b;
    public final /* synthetic */ long c;

    public /* synthetic */ fv7(hv7 hv7Var, long j, byte b) {
        this.a = b;
        this.b = hv7Var;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.c;
        hv7 hv7Var = this.b;
        switch (b) {
            case 0:
                hv7Var.a.presentFragment(zv1.fa(j));
                break;
            case 1:
                hv7Var.a.presentFragment(ProfileActivity.d3(j));
                break;
            default:
                su7 su7Var = hv7Var.a;
                Activity parentActivity = su7Var.getParentActivity();
                int i = p0c.oj;
                k0c k0cVar = hv7Var.b;
                b41 v = j41.v(parentActivity, su7Var, null, 1, this.c, 1, p0c.u0(i, k0cVar), p0c.u0(p0c.qj, k0cVar), 5000, true, null);
                v.k = true;
                v.k(true);
                break;
        }
    }
}
