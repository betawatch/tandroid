// default package

import android.app.Activity;
import android.app.Fragment;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class it8 extends z34 {
    final /* synthetic */ jt8 this$0;

    /* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
    public static final class a extends z34 {
        final /* synthetic */ jt8 this$0;

        public a(jt8 jt8Var) {
            this.this$0 = jt8Var;
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostResumed(Activity activity) {
            activity.getClass();
            this.this$0.a();
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostStarted(Activity activity) {
            activity.getClass();
            jt8 jt8Var = this.this$0;
            int i = jt8Var.a + 1;
            jt8Var.a = i;
            if (i == 1 && jt8Var.d) {
                jt8Var.f.e(a66.ON_START);
                jt8Var.d = false;
            }
        }
    }

    public it8(jt8 jt8Var) {
        this.this$0 = jt8Var;
    }

    @Override // z34, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        activity.getClass();
        if (Build.VERSION.SDK_INT < 29) {
            int i = lg9.b;
            Fragment findFragmentByTag = activity.getFragmentManager().findFragmentByTag("androidx.lifecycle.LifecycleDispatcher.report_fragment_tag");
            findFragmentByTag.getClass();
            ((lg9) findFragmentByTag).a = this.this$0.n;
        }
    }

    @Override // z34, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        activity.getClass();
        jt8 jt8Var = this.this$0;
        int i = jt8Var.b - 1;
        jt8Var.b = i;
        if (i == 0) {
            Handler handler = jt8Var.e;
            handler.getClass();
            handler.postDelayed(jt8Var.h, 700L);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPreCreated(Activity activity, Bundle bundle) {
        activity.getClass();
        ht8.a(activity, new a(this.this$0));
    }

    @Override // z34, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        activity.getClass();
        jt8 jt8Var = this.this$0;
        int i = jt8Var.a - 1;
        jt8Var.a = i;
        if (i == 0 && jt8Var.c) {
            jt8Var.f.e(a66.ON_STOP);
            jt8Var.d = true;
        }
    }
}
