// default package

import android.app.Activity;
import android.app.Fragment;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class cz8 extends q54 {
    final /* synthetic */ dz8 this$0;

    /* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
    public static final class a extends q54 {
        final /* synthetic */ dz8 this$0;

        public a(dz8 dz8Var) {
            this.this$0 = dz8Var;
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostResumed(Activity activity) {
            activity.getClass();
            this.this$0.a();
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostStarted(Activity activity) {
            activity.getClass();
            dz8 dz8Var = this.this$0;
            int i = dz8Var.a + 1;
            dz8Var.a = i;
            if (i == 1 && dz8Var.d) {
                dz8Var.f.e(ca6.ON_START);
                dz8Var.d = false;
            }
        }
    }

    public cz8(dz8 dz8Var) {
        this.this$0 = dz8Var;
    }

    @Override // q54, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        activity.getClass();
        if (Build.VERSION.SDK_INT < 29) {
            int i = pm9.b;
            Fragment findFragmentByTag = activity.getFragmentManager().findFragmentByTag("androidx.lifecycle.LifecycleDispatcher.report_fragment_tag");
            findFragmentByTag.getClass();
            ((pm9) findFragmentByTag).a = this.this$0.n;
        }
    }

    @Override // q54, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        activity.getClass();
        dz8 dz8Var = this.this$0;
        int i = dz8Var.b - 1;
        dz8Var.b = i;
        if (i == 0) {
            Handler handler = dz8Var.e;
            handler.getClass();
            handler.postDelayed(dz8Var.h, 700L);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPreCreated(Activity activity, Bundle bundle) {
        activity.getClass();
        bz8.a(activity, new a(this.this$0));
    }

    @Override // q54, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        activity.getClass();
        dz8 dz8Var = this.this$0;
        int i = dz8Var.a - 1;
        dz8Var.a = i;
        if (i == 0 && dz8Var.c) {
            dz8Var.f.e(ca6.ON_STOP);
            dz8Var.d = true;
        }
    }
}
