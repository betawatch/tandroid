// default package

import android.app.Activity;
import android.app.Fragment;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class q49 extends l94 {
    final /* synthetic */ r49 this$0;

    /* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
    public static final class a extends l94 {
        final /* synthetic */ r49 this$0;

        public a(r49 r49Var) {
            this.this$0 = r49Var;
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostResumed(Activity activity) {
            activity.getClass();
            this.this$0.a();
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostStarted(Activity activity) {
            activity.getClass();
            r49 r49Var = this.this$0;
            int i = r49Var.a + 1;
            r49Var.a = i;
            if (i == 1 && r49Var.d) {
                r49Var.f.e(tf6.ON_START);
                r49Var.d = false;
            }
        }
    }

    public q49(r49 r49Var) {
        this.this$0 = r49Var;
    }

    @Override // l94, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        activity.getClass();
        if (Build.VERSION.SDK_INT < 29) {
            int i = ds9.b;
            Fragment findFragmentByTag = activity.getFragmentManager().findFragmentByTag("androidx.lifecycle.LifecycleDispatcher.report_fragment_tag");
            findFragmentByTag.getClass();
            ((ds9) findFragmentByTag).a = this.this$0.n;
        }
    }

    @Override // l94, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        activity.getClass();
        r49 r49Var = this.this$0;
        int i = r49Var.b - 1;
        r49Var.b = i;
        if (i == 0) {
            Handler handler = r49Var.e;
            handler.getClass();
            handler.postDelayed(r49Var.h, 700L);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPreCreated(Activity activity, Bundle bundle) {
        activity.getClass();
        p49.a(activity, new a(this.this$0));
    }

    @Override // l94, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        activity.getClass();
        r49 r49Var = this.this$0;
        int i = r49Var.a - 1;
        r49Var.a = i;
        if (i == 0 && r49Var.c) {
            r49Var.f.e(tf6.ON_STOP);
            r49Var.d = true;
        }
    }
}
