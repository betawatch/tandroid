// default package

import android.app.Activity;
import android.app.Fragment;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class ds8 extends d34 {
    final /* synthetic */ fs8 this$0;

    /* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
    public static final class a extends d34 {
        final /* synthetic */ fs8 this$0;

        public a(fs8 fs8Var) {
            this.this$0 = fs8Var;
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostResumed(Activity activity) {
            activity.getClass();
            this.this$0.a();
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostStarted(Activity activity) {
            activity.getClass();
            fs8 fs8Var = this.this$0;
            int i = fs8Var.a + 1;
            fs8Var.a = i;
            if (i == 1 && fs8Var.d) {
                fs8Var.f.e(d56.ON_START);
                fs8Var.d = false;
            }
        }
    }

    public ds8(fs8 fs8Var) {
        this.this$0 = fs8Var;
    }

    @Override // d34, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        activity.getClass();
        if (Build.VERSION.SDK_INT < 29) {
            int i = hf9.b;
            Fragment findFragmentByTag = activity.getFragmentManager().findFragmentByTag("androidx.lifecycle.LifecycleDispatcher.report_fragment_tag");
            findFragmentByTag.getClass();
            ((hf9) findFragmentByTag).a = this.this$0.n;
        }
    }

    @Override // d34, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        activity.getClass();
        fs8 fs8Var = this.this$0;
        int i = fs8Var.b - 1;
        fs8Var.b = i;
        if (i == 0) {
            Handler handler = fs8Var.e;
            handler.getClass();
            handler.postDelayed(fs8Var.h, 700L);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPreCreated(Activity activity, Bundle bundle) {
        activity.getClass();
        cs8.a(activity, new a(this.this$0));
    }

    @Override // d34, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        activity.getClass();
        fs8 fs8Var = this.this$0;
        int i = fs8Var.a - 1;
        fs8Var.a = i;
        if (i == 0 && fs8Var.c) {
            fs8Var.f.e(d56.ON_STOP);
            fs8Var.d = true;
        }
    }
}
