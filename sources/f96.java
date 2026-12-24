// default package

import android.window.BackEvent;
import android.window.OnBackAnimationCallback;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class f96 implements OnBackAnimationCallback {
    public boolean b;
    public boolean e;
    public final /* synthetic */ LaunchActivity f;
    public final qo a = new qo((int[]) null);
    public boolean c = false;
    public boolean d = false;

    public f96(LaunchActivity launchActivity) {
        this.f = launchActivity;
    }

    public final void onBackCancelled() {
        ActionBarLayout actionBarLayout;
        this.c = false;
        this.d = false;
        if (this.b) {
            this.a.e();
            this.b = false;
        }
        if (bm.S1() || (actionBarLayout = this.f.p0) == null || !actionBarLayout.j1) {
            return;
        }
        actionBarLayout.j1 = false;
        actionBarLayout.d(true);
    }

    public final void onBackInvoked() {
        this.d = true;
        if (this.b) {
            this.a.e();
            this.b = false;
        }
        boolean S1 = bm.S1();
        LaunchActivity launchActivity = this.f;
        if (S1) {
            launchActivity.onBackPressed();
            return;
        }
        if (launchActivity.e0(true)) {
            ActionBarLayout actionBarLayout = launchActivity.p0;
            if (actionBarLayout == null) {
                launchActivity.onBackPressed();
            } else if (!actionBarLayout.j1) {
                actionBarLayout.F();
            } else {
                actionBarLayout.j1 = false;
                actionBarLayout.d(false);
            }
        }
    }

    public final void onBackProgressed(BackEvent backEvent) {
        ActionBarLayout actionBarLayout;
        ActionBarLayout actionBarLayout2;
        if (this.c && this.d) {
            return;
        }
        float progress = backEvent.getProgress();
        boolean z = this.e;
        LaunchActivity launchActivity = this.f;
        if (!z && progress > 0.015f) {
            this.e = true;
            if (!bm.S1() && launchActivity.e0(false) && (actionBarLayout2 = launchActivity.p0) != null && actionBarLayout2.G(backEvent.getTouchX(), backEvent.getTouchY()) && !this.b) {
                this.a.d();
                this.b = true;
            }
        }
        float max = Math.max(0.0f, progress - 0.015f) / 0.985f;
        if (bm.S1() || (actionBarLayout = launchActivity.p0) == null || !actionBarLayout.j1) {
            return;
        }
        float interpolation = a73.l.getInterpolation(max) * bm.M(56.0f);
        actionBarLayout.l1 = max > 0.0f;
        actionBarLayout.s.setTranslationX(interpolation);
        actionBarLayout.setInnerTranslationX(interpolation);
    }

    public final void onBackStarted(BackEvent backEvent) {
        this.c = true;
        this.d = false;
        this.e = false;
    }
}
