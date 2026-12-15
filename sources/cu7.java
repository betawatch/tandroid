// default package

import android.app.Activity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cu7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ eu7 b;
    public final /* synthetic */ long c;

    public /* synthetic */ cu7(eu7 eu7Var, long j, byte b) {
        this.a = b;
        this.b = eu7Var;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.c;
        eu7 eu7Var = this.b;
        switch (b) {
            case 0:
                eu7Var.a.presentFragment(gw1.da(j));
                break;
            case 1:
                eu7Var.a.presentFragment(ProfileActivity.b3(j));
                break;
            default:
                pt7 pt7Var = eu7Var.a;
                Activity parentActivity = pt7Var.getParentActivity();
                int i = gyb.oj;
                cyb cybVar = eu7Var.b;
                e41 v = m41.v(parentActivity, pt7Var, null, 1, this.c, 1, gyb.u0(i, cybVar), gyb.u0(gyb.qj, cybVar), 5000, true, null);
                v.k = true;
                v.k(true);
                break;
        }
    }
}
