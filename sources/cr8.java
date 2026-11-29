// default package

import android.app.Activity;
import android.app.Fragment;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class cr8 extends w34 {
    final /* synthetic */ er8 this$0;

    /* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
    public static final class a extends w34 {
        final /* synthetic */ er8 this$0;

        public a(er8 er8Var) {
            this.this$0 = er8Var;
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostResumed(Activity activity) {
            activity.getClass();
            this.this$0.a();
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostStarted(Activity activity) {
            activity.getClass();
            er8 er8Var = this.this$0;
            int i = er8Var.a + 1;
            er8Var.a = i;
            if (i == 1 && er8Var.d) {
                er8Var.f.e(v46.ON_START);
                er8Var.d = false;
            }
        }
    }

    public cr8(er8 er8Var) {
        this.this$0 = er8Var;
    }

    @Override // w34, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        activity.getClass();
        if (Build.VERSION.SDK_INT < 29) {
            int i = ke9.b;
            Fragment findFragmentByTag = activity.getFragmentManager().findFragmentByTag("androidx.lifecycle.LifecycleDispatcher.report_fragment_tag");
            findFragmentByTag.getClass();
            ((ke9) findFragmentByTag).a = this.this$0.n;
        }
    }

    @Override // w34, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        activity.getClass();
        er8 er8Var = this.this$0;
        int i = er8Var.b - 1;
        er8Var.b = i;
        if (i == 0) {
            Handler handler = er8Var.e;
            handler.getClass();
            handler.postDelayed(er8Var.h, 700L);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPreCreated(Activity activity, Bundle bundle) {
        activity.getClass();
        br8.a(activity, new a(this.this$0));
    }

    @Override // w34, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        activity.getClass();
        er8 er8Var = this.this$0;
        int i = er8Var.a - 1;
        er8Var.a = i;
        if (i == 0 && er8Var.c) {
            er8Var.f.e(v46.ON_STOP);
            er8Var.d = true;
        }
    }
}
