// default package

import android.app.Activity;
import android.app.Fragment;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class jx8 extends r54 {
    final /* synthetic */ lx8 this$0;

    /* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
    public static final class a extends r54 {
        final /* synthetic */ lx8 this$0;

        public a(lx8 lx8Var) {
            this.this$0 = lx8Var;
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostResumed(Activity activity) {
            activity.getClass();
            this.this$0.a();
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostStarted(Activity activity) {
            activity.getClass();
            lx8 lx8Var = this.this$0;
            int i = lx8Var.a + 1;
            lx8Var.a = i;
            if (i == 1 && lx8Var.d) {
                lx8Var.f.e(n96.ON_START);
                lx8Var.d = false;
            }
        }
    }

    public jx8(lx8 lx8Var) {
        this.this$0 = lx8Var;
    }

    @Override // r54, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        activity.getClass();
        if (Build.VERSION.SDK_INT < 29) {
            int i = rk9.b;
            Fragment findFragmentByTag = activity.getFragmentManager().findFragmentByTag("androidx.lifecycle.LifecycleDispatcher.report_fragment_tag");
            findFragmentByTag.getClass();
            ((rk9) findFragmentByTag).a = this.this$0.n;
        }
    }

    @Override // r54, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        activity.getClass();
        lx8 lx8Var = this.this$0;
        int i = lx8Var.b - 1;
        lx8Var.b = i;
        if (i == 0) {
            Handler handler = lx8Var.e;
            handler.getClass();
            handler.postDelayed(lx8Var.h, 700L);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPreCreated(Activity activity, Bundle bundle) {
        activity.getClass();
        ix8.a(activity, new a(this.this$0));
    }

    @Override // r54, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        activity.getClass();
        lx8 lx8Var = this.this$0;
        int i = lx8Var.a - 1;
        lx8Var.a = i;
        if (i == 0 && lx8Var.c) {
            lx8Var.f.e(n96.ON_STOP);
            lx8Var.d = true;
        }
    }
}
