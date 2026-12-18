// default package

import android.app.Activity;
import android.app.Fragment;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class f49 extends l84 {
    final /* synthetic */ g49 this$0;

    /* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
    public static final class a extends l84 {
        final /* synthetic */ g49 this$0;

        public a(g49 g49Var) {
            this.this$0 = g49Var;
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostResumed(Activity activity) {
            activity.getClass();
            this.this$0.a();
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostStarted(Activity activity) {
            activity.getClass();
            g49 g49Var = this.this$0;
            int i = g49Var.a + 1;
            g49Var.a = i;
            if (i == 1 && g49Var.d) {
                g49Var.f.e(ue6.ON_START);
                g49Var.d = false;
            }
        }
    }

    public f49(g49 g49Var) {
        this.this$0 = g49Var;
    }

    @Override // l84, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        activity.getClass();
        if (Build.VERSION.SDK_INT < 29) {
            int i = rr9.b;
            Fragment findFragmentByTag = activity.getFragmentManager().findFragmentByTag("androidx.lifecycle.LifecycleDispatcher.report_fragment_tag");
            findFragmentByTag.getClass();
            ((rr9) findFragmentByTag).a = this.this$0.n;
        }
    }

    @Override // l84, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        activity.getClass();
        g49 g49Var = this.this$0;
        int i = g49Var.b - 1;
        g49Var.b = i;
        if (i == 0) {
            Handler handler = g49Var.e;
            handler.getClass();
            handler.postDelayed(g49Var.h, 700L);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPreCreated(Activity activity, Bundle bundle) {
        activity.getClass();
        e49.a(activity, new a(this.this$0));
    }

    @Override // l84, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        activity.getClass();
        g49 g49Var = this.this$0;
        int i = g49Var.a - 1;
        g49Var.a = i;
        if (i == 0 && g49Var.c) {
            g49Var.f.e(ue6.ON_STOP);
            g49Var.d = true;
        }
    }
}
