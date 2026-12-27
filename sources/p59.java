// default package

import android.app.Activity;
import android.app.Fragment;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class p59 extends m94 {
    final /* synthetic */ q59 this$0;

    /* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
    public static final class a extends m94 {
        final /* synthetic */ q59 this$0;

        public a(q59 q59Var) {
            this.this$0 = q59Var;
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostResumed(Activity activity) {
            activity.getClass();
            this.this$0.a();
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostStarted(Activity activity) {
            activity.getClass();
            q59 q59Var = this.this$0;
            int i = q59Var.a + 1;
            q59Var.a = i;
            if (i == 1 && q59Var.d) {
                q59Var.f.e(vf6.ON_START);
                q59Var.d = false;
            }
        }
    }

    public p59(q59 q59Var) {
        this.this$0 = q59Var;
    }

    @Override // m94, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        activity.getClass();
        if (Build.VERSION.SDK_INT < 29) {
            int i = ct9.b;
            Fragment findFragmentByTag = activity.getFragmentManager().findFragmentByTag("androidx.lifecycle.LifecycleDispatcher.report_fragment_tag");
            findFragmentByTag.getClass();
            ((ct9) findFragmentByTag).a = this.this$0.n;
        }
    }

    @Override // m94, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        activity.getClass();
        q59 q59Var = this.this$0;
        int i = q59Var.b - 1;
        q59Var.b = i;
        if (i == 0) {
            Handler handler = q59Var.e;
            handler.getClass();
            handler.postDelayed(q59Var.h, 700L);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPreCreated(Activity activity, Bundle bundle) {
        activity.getClass();
        o59.a(activity, new a(this.this$0));
    }

    @Override // m94, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        activity.getClass();
        q59 q59Var = this.this$0;
        int i = q59Var.a - 1;
        q59Var.a = i;
        if (i == 0 && q59Var.c) {
            q59Var.f.e(vf6.ON_STOP);
            q59Var.d = true;
        }
    }
}
