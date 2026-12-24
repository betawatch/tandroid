// default package

import android.app.Activity;
import android.app.Fragment;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class u59 extends s94 {
    final /* synthetic */ v59 this$0;

    /* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
    public static final class a extends s94 {
        final /* synthetic */ v59 this$0;

        public a(v59 v59Var) {
            this.this$0 = v59Var;
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostResumed(Activity activity) {
            activity.getClass();
            this.this$0.a();
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostStarted(Activity activity) {
            activity.getClass();
            v59 v59Var = this.this$0;
            int i = v59Var.a + 1;
            v59Var.a = i;
            if (i == 1 && v59Var.d) {
                v59Var.f.e(dg6.ON_START);
                v59Var.d = false;
            }
        }
    }

    public u59(v59 v59Var) {
        this.this$0 = v59Var;
    }

    @Override // s94, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        activity.getClass();
        if (Build.VERSION.SDK_INT < 29) {
            int i = jt9.b;
            Fragment findFragmentByTag = activity.getFragmentManager().findFragmentByTag("androidx.lifecycle.LifecycleDispatcher.report_fragment_tag");
            findFragmentByTag.getClass();
            ((jt9) findFragmentByTag).a = this.this$0.n;
        }
    }

    @Override // s94, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        activity.getClass();
        v59 v59Var = this.this$0;
        int i = v59Var.b - 1;
        v59Var.b = i;
        if (i == 0) {
            Handler handler = v59Var.e;
            handler.getClass();
            handler.postDelayed(v59Var.h, 700L);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPreCreated(Activity activity, Bundle bundle) {
        activity.getClass();
        t59.a(activity, new a(this.this$0));
    }

    @Override // s94, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        activity.getClass();
        v59 v59Var = this.this$0;
        int i = v59Var.a - 1;
        v59Var.a = i;
        if (i == 0 && v59Var.c) {
            v59Var.f.e(dg6.ON_STOP);
            v59Var.d = true;
        }
    }
}
