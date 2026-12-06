// default package

import android.app.Activity;
import android.app.Fragment;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class lv8 extends z44 {
    final /* synthetic */ mv8 this$0;

    /* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
    public static final class a extends z44 {
        final /* synthetic */ mv8 this$0;

        public a(mv8 mv8Var) {
            this.this$0 = mv8Var;
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostResumed(Activity activity) {
            activity.getClass();
            this.this$0.a();
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostStarted(Activity activity) {
            activity.getClass();
            mv8 mv8Var = this.this$0;
            int i = mv8Var.a + 1;
            mv8Var.a = i;
            if (i == 1 && mv8Var.d) {
                mv8Var.f.e(k76.ON_START);
                mv8Var.d = false;
            }
        }
    }

    public lv8(mv8 mv8Var) {
        this.this$0 = mv8Var;
    }

    @Override // z44, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        activity.getClass();
        if (Build.VERSION.SDK_INT < 29) {
            int i = ri9.b;
            Fragment findFragmentByTag = activity.getFragmentManager().findFragmentByTag("androidx.lifecycle.LifecycleDispatcher.report_fragment_tag");
            findFragmentByTag.getClass();
            ((ri9) findFragmentByTag).a = this.this$0.n;
        }
    }

    @Override // z44, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        activity.getClass();
        mv8 mv8Var = this.this$0;
        int i = mv8Var.b - 1;
        mv8Var.b = i;
        if (i == 0) {
            Handler handler = mv8Var.e;
            handler.getClass();
            handler.postDelayed(mv8Var.h, 700L);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPreCreated(Activity activity, Bundle bundle) {
        activity.getClass();
        kv8.a(activity, new a(this.this$0));
    }

    @Override // z44, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        activity.getClass();
        mv8 mv8Var = this.this$0;
        int i = mv8Var.a - 1;
        mv8Var.a = i;
        if (i == 0 && mv8Var.c) {
            mv8Var.f.e(k76.ON_STOP);
            mv8Var.d = true;
        }
    }
}
