// default package

import android.window.OnBackInvokedCallback;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class df6 implements OnBackInvokedCallback {
    public final /* synthetic */ LaunchActivity a;

    public df6(LaunchActivity launchActivity) {
        this.a = launchActivity;
    }

    public final void onBackInvoked() {
        boolean S1 = cn.S1();
        LaunchActivity launchActivity = this.a;
        if (S1) {
            launchActivity.onBackPressed();
            return;
        }
        if (launchActivity.e0(true)) {
            ActionBarLayout actionBarLayout = launchActivity.s0;
            if (actionBarLayout == null) {
                launchActivity.onBackPressed();
            } else if (!actionBarLayout.m1) {
                actionBarLayout.F();
            } else {
                actionBarLayout.m1 = false;
                actionBarLayout.d(false);
            }
        }
    }
}
