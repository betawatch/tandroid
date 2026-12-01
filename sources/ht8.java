// default package

import android.app.Activity;
import android.app.Fragment;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class ht8 extends a44 {
    final /* synthetic */ it8 this$0;

    /* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
    public static final class a extends a44 {
        final /* synthetic */ it8 this$0;

        public a(it8 it8Var) {
            this.this$0 = it8Var;
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostResumed(Activity activity) {
            activity.getClass();
            this.this$0.a();
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostStarted(Activity activity) {
            activity.getClass();
            it8 it8Var = this.this$0;
            int i = it8Var.a + 1;
            it8Var.a = i;
            if (i == 1 && it8Var.d) {
                it8Var.f.e(b66.ON_START);
                it8Var.d = false;
            }
        }
    }

    public ht8(it8 it8Var) {
        this.this$0 = it8Var;
    }

    @Override // a44, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        activity.getClass();
        if (Build.VERSION.SDK_INT < 29) {
            int i = lg9.b;
            Fragment findFragmentByTag = activity.getFragmentManager().findFragmentByTag("androidx.lifecycle.LifecycleDispatcher.report_fragment_tag");
            findFragmentByTag.getClass();
            ((lg9) findFragmentByTag).a = this.this$0.n;
        }
    }

    @Override // a44, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        activity.getClass();
        it8 it8Var = this.this$0;
        int i = it8Var.b - 1;
        it8Var.b = i;
        if (i == 0) {
            Handler handler = it8Var.e;
            handler.getClass();
            handler.postDelayed(it8Var.h, 700L);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPreCreated(Activity activity, Bundle bundle) {
        activity.getClass();
        gt8.a(activity, new a(this.this$0));
    }

    @Override // a44, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        activity.getClass();
        it8 it8Var = this.this$0;
        int i = it8Var.a - 1;
        it8Var.a = i;
        if (i == 0 && it8Var.c) {
            it8Var.f.e(b66.ON_STOP);
            it8Var.d = true;
        }
    }
}
