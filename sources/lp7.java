// default package

import android.app.Activity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lp7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ np7 b;
    public final /* synthetic */ long c;

    public /* synthetic */ lp7(np7 np7Var, long j, byte b) {
        this.a = b;
        this.b = np7Var;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.c;
        np7 np7Var = this.b;
        switch (b) {
            case 0:
                np7Var.a.presentFragment(cv1.fa(j));
                break;
            case 1:
                np7Var.a.presentFragment(ProfileActivity.P2(j));
                break;
            default:
                ep7 ep7Var = np7Var.a;
                Activity parentActivity = ep7Var.getParentActivity();
                int i = xrb.wj;
                trb trbVar = np7Var.b;
                w21 v = e31.v(parentActivity, ep7Var, null, 1, this.c, 1, xrb.v0(i, trbVar), xrb.v0(xrb.yj, trbVar), 5000, true, null);
                v.k = true;
                v.k(true);
                break;
        }
    }
}
