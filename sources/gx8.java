// default package

import android.app.Activity;
import android.app.Fragment;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class gx8 extends p54 {
    final /* synthetic */ ix8 this$0;

    /* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
    public static final class a extends p54 {
        final /* synthetic */ ix8 this$0;

        public a(ix8 ix8Var) {
            this.this$0 = ix8Var;
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostResumed(Activity activity) {
            activity.getClass();
            this.this$0.a();
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostStarted(Activity activity) {
            activity.getClass();
            ix8 ix8Var = this.this$0;
            int i = ix8Var.a + 1;
            ix8Var.a = i;
            if (i == 1 && ix8Var.d) {
                ix8Var.f.e(l96.ON_START);
                ix8Var.d = false;
            }
        }
    }

    public gx8(ix8 ix8Var) {
        this.this$0 = ix8Var;
    }

    @Override // p54, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        activity.getClass();
        if (Build.VERSION.SDK_INT < 29) {
            int i = ok9.b;
            Fragment findFragmentByTag = activity.getFragmentManager().findFragmentByTag("androidx.lifecycle.LifecycleDispatcher.report_fragment_tag");
            findFragmentByTag.getClass();
            ((ok9) findFragmentByTag).a = this.this$0.n;
        }
    }

    @Override // p54, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        activity.getClass();
        ix8 ix8Var = this.this$0;
        int i = ix8Var.b - 1;
        ix8Var.b = i;
        if (i == 0) {
            Handler handler = ix8Var.e;
            handler.getClass();
            handler.postDelayed(ix8Var.h, 700L);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPreCreated(Activity activity, Bundle bundle) {
        activity.getClass();
        fx8.a(activity, new a(this.this$0));
    }

    @Override // p54, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        activity.getClass();
        ix8 ix8Var = this.this$0;
        int i = ix8Var.a - 1;
        ix8Var.a = i;
        if (i == 0 && ix8Var.c) {
            ix8Var.f.e(l96.ON_STOP);
            ix8Var.d = true;
        }
    }
}
