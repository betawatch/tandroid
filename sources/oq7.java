// default package

import android.app.Activity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class oq7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qq7 b;
    public final /* synthetic */ long c;

    public /* synthetic */ oq7(qq7 qq7Var, long j, byte b) {
        this.a = b;
        this.b = qq7Var;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.c;
        qq7 qq7Var = this.b;
        switch (b) {
            case 0:
                qq7Var.a.presentFragment(ov1.ga(j));
                break;
            case 1:
                qq7Var.a.presentFragment(ProfileActivity.Q2(j));
                break;
            default:
                hq7 hq7Var = qq7Var.a;
                Activity parentActivity = hq7Var.getParentActivity();
                int i = etb.wj;
                atb atbVar = qq7Var.b;
                h31 v = p31.v(parentActivity, hq7Var, null, 1, this.c, 1, etb.v0(i, atbVar), etb.v0(etb.yj, atbVar), 5000, true, null);
                v.k = true;
                v.k(true);
                break;
        }
    }
}
