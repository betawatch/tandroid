// default package

import android.window.OnBackInvokedCallback;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class gf6 implements OnBackInvokedCallback {
    public final /* synthetic */ LaunchActivity a;

    public gf6(LaunchActivity launchActivity) {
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
