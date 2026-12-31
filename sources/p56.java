// default package

import android.window.OnBackInvokedCallback;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class p56 implements OnBackInvokedCallback {
    public final /* synthetic */ LaunchActivity a;

    public p56(LaunchActivity launchActivity) {
        this.a = launchActivity;
    }

    public final void onBackInvoked() {
        boolean S1 = pm.S1();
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
