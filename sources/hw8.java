// default package

import android.app.Activity;
import android.app.Fragment;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class hw8 extends b54 {
    final /* synthetic */ iw8 this$0;

    /* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
    public static final class a extends b54 {
        final /* synthetic */ iw8 this$0;

        public a(iw8 iw8Var) {
            this.this$0 = iw8Var;
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostResumed(Activity activity) {
            activity.getClass();
            this.this$0.a();
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostStarted(Activity activity) {
            activity.getClass();
            iw8 iw8Var = this.this$0;
            int i = iw8Var.a + 1;
            iw8Var.a = i;
            if (i == 1 && iw8Var.d) {
                iw8Var.f.e(p86.ON_START);
                iw8Var.d = false;
            }
        }
    }

    public hw8(iw8 iw8Var) {
        this.this$0 = iw8Var;
    }

    @Override // b54, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        activity.getClass();
        if (Build.VERSION.SDK_INT < 29) {
            int i = nj9.b;
            Fragment findFragmentByTag = activity.getFragmentManager().findFragmentByTag("androidx.lifecycle.LifecycleDispatcher.report_fragment_tag");
            findFragmentByTag.getClass();
            ((nj9) findFragmentByTag).a = this.this$0.n;
        }
    }

    @Override // b54, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        activity.getClass();
        iw8 iw8Var = this.this$0;
        int i = iw8Var.b - 1;
        iw8Var.b = i;
        if (i == 0) {
            Handler handler = iw8Var.e;
            handler.getClass();
            handler.postDelayed(iw8Var.h, 700L);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPreCreated(Activity activity, Bundle bundle) {
        activity.getClass();
        gw8.a(activity, new a(this.this$0));
    }

    @Override // b54, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        activity.getClass();
        iw8 iw8Var = this.this$0;
        int i = iw8Var.a - 1;
        iw8Var.a = i;
        if (i == 0 && iw8Var.c) {
            iw8Var.f.e(p86.ON_STOP);
            iw8Var.d = true;
        }
    }
}
