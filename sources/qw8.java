// default package

import android.app.Activity;
import android.app.Fragment;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class qw8 extends d54 {
    final /* synthetic */ rw8 this$0;

    /* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
    public static final class a extends d54 {
        final /* synthetic */ rw8 this$0;

        public a(rw8 rw8Var) {
            this.this$0 = rw8Var;
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostResumed(Activity activity) {
            activity.getClass();
            this.this$0.a();
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostStarted(Activity activity) {
            activity.getClass();
            rw8 rw8Var = this.this$0;
            int i = rw8Var.a + 1;
            rw8Var.a = i;
            if (i == 1 && rw8Var.d) {
                rw8Var.f.e(r86.ON_START);
                rw8Var.d = false;
            }
        }
    }

    public qw8(rw8 rw8Var) {
        this.this$0 = rw8Var;
    }

    @Override // d54, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        activity.getClass();
        if (Build.VERSION.SDK_INT < 29) {
            int i = wj9.b;
            Fragment findFragmentByTag = activity.getFragmentManager().findFragmentByTag("androidx.lifecycle.LifecycleDispatcher.report_fragment_tag");
            findFragmentByTag.getClass();
            ((wj9) findFragmentByTag).a = this.this$0.n;
        }
    }

    @Override // d54, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        activity.getClass();
        rw8 rw8Var = this.this$0;
        int i = rw8Var.b - 1;
        rw8Var.b = i;
        if (i == 0) {
            Handler handler = rw8Var.e;
            handler.getClass();
            handler.postDelayed(rw8Var.h, 700L);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPreCreated(Activity activity, Bundle bundle) {
        activity.getClass();
        pw8.a(activity, new a(this.this$0));
    }

    @Override // d54, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        activity.getClass();
        rw8 rw8Var = this.this$0;
        int i = rw8Var.a - 1;
        rw8Var.a = i;
        if (i == 0 && rw8Var.c) {
            rw8Var.f.e(r86.ON_STOP);
            rw8Var.d = true;
        }
    }
}
