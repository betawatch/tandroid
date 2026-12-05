// default package

import android.app.Activity;
import android.app.Fragment;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class gv8 extends v44 {
    final /* synthetic */ hv8 this$0;

    /* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
    public static final class a extends v44 {
        final /* synthetic */ hv8 this$0;

        public a(hv8 hv8Var) {
            this.this$0 = hv8Var;
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostResumed(Activity activity) {
            activity.getClass();
            this.this$0.a();
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostStarted(Activity activity) {
            activity.getClass();
            hv8 hv8Var = this.this$0;
            int i = hv8Var.a + 1;
            hv8Var.a = i;
            if (i == 1 && hv8Var.d) {
                hv8Var.f.e(f76.ON_START);
                hv8Var.d = false;
            }
        }
    }

    public gv8(hv8 hv8Var) {
        this.this$0 = hv8Var;
    }

    @Override // v44, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        activity.getClass();
        if (Build.VERSION.SDK_INT < 29) {
            int i = gi9.b;
            Fragment findFragmentByTag = activity.getFragmentManager().findFragmentByTag("androidx.lifecycle.LifecycleDispatcher.report_fragment_tag");
            findFragmentByTag.getClass();
            ((gi9) findFragmentByTag).a = this.this$0.n;
        }
    }

    @Override // v44, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        activity.getClass();
        hv8 hv8Var = this.this$0;
        int i = hv8Var.b - 1;
        hv8Var.b = i;
        if (i == 0) {
            Handler handler = hv8Var.e;
            handler.getClass();
            handler.postDelayed(hv8Var.h, 700L);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPreCreated(Activity activity, Bundle bundle) {
        activity.getClass();
        fv8.a(activity, new a(this.this$0));
    }

    @Override // v44, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        activity.getClass();
        hv8 hv8Var = this.this$0;
        int i = hv8Var.a - 1;
        hv8Var.a = i;
        if (i == 0 && hv8Var.c) {
            hv8Var.f.e(f76.ON_STOP);
            hv8Var.d = true;
        }
    }
}
