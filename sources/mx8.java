// default package

import android.app.Activity;
import android.app.Fragment;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class mx8 extends s54 {
    final /* synthetic */ ox8 this$0;

    /* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
    public static final class a extends s54 {
        final /* synthetic */ ox8 this$0;

        public a(ox8 ox8Var) {
            this.this$0 = ox8Var;
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostResumed(Activity activity) {
            activity.getClass();
            this.this$0.a();
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostStarted(Activity activity) {
            activity.getClass();
            ox8 ox8Var = this.this$0;
            int i = ox8Var.a + 1;
            ox8Var.a = i;
            if (i == 1 && ox8Var.d) {
                ox8Var.f.e(q96.ON_START);
                ox8Var.d = false;
            }
        }
    }

    public mx8(ox8 ox8Var) {
        this.this$0 = ox8Var;
    }

    @Override // s54, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        activity.getClass();
        if (Build.VERSION.SDK_INT < 29) {
            int i = uk9.b;
            Fragment findFragmentByTag = activity.getFragmentManager().findFragmentByTag("androidx.lifecycle.LifecycleDispatcher.report_fragment_tag");
            findFragmentByTag.getClass();
            ((uk9) findFragmentByTag).a = this.this$0.n;
        }
    }

    @Override // s54, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        activity.getClass();
        ox8 ox8Var = this.this$0;
        int i = ox8Var.b - 1;
        ox8Var.b = i;
        if (i == 0) {
            Handler handler = ox8Var.e;
            handler.getClass();
            handler.postDelayed(ox8Var.h, 700L);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPreCreated(Activity activity, Bundle bundle) {
        activity.getClass();
        lx8.a(activity, new a(this.this$0));
    }

    @Override // s54, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        activity.getClass();
        ox8 ox8Var = this.this$0;
        int i = ox8Var.a - 1;
        ox8Var.a = i;
        if (i == 0 && ox8Var.c) {
            ox8Var.f.e(q96.ON_STOP);
            ox8Var.d = true;
        }
    }
}
