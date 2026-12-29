// default package

import android.app.Activity;
import android.app.Fragment;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class sy8 extends x54 {
    final /* synthetic */ ty8 this$0;

    /* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
    public static final class a extends x54 {
        final /* synthetic */ ty8 this$0;

        public a(ty8 ty8Var) {
            this.this$0 = ty8Var;
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostResumed(Activity activity) {
            activity.getClass();
            this.this$0.a();
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostStarted(Activity activity) {
            activity.getClass();
            ty8 ty8Var = this.this$0;
            int i = ty8Var.a + 1;
            ty8Var.a = i;
            if (i == 1 && ty8Var.d) {
                ty8Var.f.e(x96.ON_START);
                ty8Var.d = false;
            }
        }
    }

    public sy8(ty8 ty8Var) {
        this.this$0 = ty8Var;
    }

    @Override // x54, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        activity.getClass();
        if (Build.VERSION.SDK_INT < 29) {
            int i = pl9.b;
            Fragment findFragmentByTag = activity.getFragmentManager().findFragmentByTag("androidx.lifecycle.LifecycleDispatcher.report_fragment_tag");
            findFragmentByTag.getClass();
            ((pl9) findFragmentByTag).a = this.this$0.n;
        }
    }

    @Override // x54, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        activity.getClass();
        ty8 ty8Var = this.this$0;
        int i = ty8Var.b - 1;
        ty8Var.b = i;
        if (i == 0) {
            Handler handler = ty8Var.e;
            handler.getClass();
            handler.postDelayed(ty8Var.h, 700L);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPreCreated(Activity activity, Bundle bundle) {
        activity.getClass();
        ry8.a(activity, new a(this.this$0));
    }

    @Override // x54, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        activity.getClass();
        ty8 ty8Var = this.this$0;
        int i = ty8Var.a - 1;
        ty8Var.a = i;
        if (i == 0 && ty8Var.c) {
            ty8Var.f.e(x96.ON_STOP);
            ty8Var.d = true;
        }
    }
}
