// default package

import android.app.Activity;
import android.app.Fragment;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class st8 extends z34 {
    final /* synthetic */ tt8 this$0;

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static final class a extends z34 {
        final /* synthetic */ tt8 this$0;

        public a(tt8 tt8Var) {
            this.this$0 = tt8Var;
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostResumed(Activity activity) {
            activity.getClass();
            this.this$0.a();
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostStarted(Activity activity) {
            activity.getClass();
            tt8 tt8Var = this.this$0;
            int i = tt8Var.a + 1;
            tt8Var.a = i;
            if (i == 1 && tt8Var.d) {
                tt8Var.f.e(m66.ON_START);
                tt8Var.d = false;
            }
        }
    }

    public st8(tt8 tt8Var) {
        this.this$0 = tt8Var;
    }

    @Override // z34, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        activity.getClass();
        if (Build.VERSION.SDK_INT < 29) {
            int i = eg9.b;
            Fragment findFragmentByTag = activity.getFragmentManager().findFragmentByTag("androidx.lifecycle.LifecycleDispatcher.report_fragment_tag");
            findFragmentByTag.getClass();
            ((eg9) findFragmentByTag).a = this.this$0.n;
        }
    }

    @Override // z34, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        activity.getClass();
        tt8 tt8Var = this.this$0;
        int i = tt8Var.b - 1;
        tt8Var.b = i;
        if (i == 0) {
            Handler handler = tt8Var.e;
            handler.getClass();
            handler.postDelayed(tt8Var.h, 700L);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPreCreated(Activity activity, Bundle bundle) {
        activity.getClass();
        rt8.a(activity, new a(this.this$0));
    }

    @Override // z34, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        activity.getClass();
        tt8 tt8Var = this.this$0;
        int i = tt8Var.a - 1;
        tt8Var.a = i;
        if (i == 0 && tt8Var.c) {
            tt8Var.f.e(m66.ON_STOP);
            tt8Var.d = true;
        }
    }
}
