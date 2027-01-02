// default package

import android.app.Activity;
import android.app.Fragment;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class pq8 extends g24 {
    final /* synthetic */ qq8 this$0;

    /* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
    public static final class a extends g24 {
        final /* synthetic */ qq8 this$0;

        public a(qq8 qq8Var) {
            this.this$0 = qq8Var;
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostResumed(Activity activity) {
            activity.getClass();
            this.this$0.a();
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostStarted(Activity activity) {
            activity.getClass();
            qq8 qq8Var = this.this$0;
            int i = qq8Var.a + 1;
            qq8Var.a = i;
            if (i == 1 && qq8Var.d) {
                qq8Var.f.e(h46.ON_START);
                qq8Var.d = false;
            }
        }
    }

    public pq8(qq8 qq8Var) {
        this.this$0 = qq8Var;
    }

    @Override // g24, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        activity.getClass();
        if (Build.VERSION.SDK_INT < 29) {
            int i = lc9.b;
            Fragment findFragmentByTag = activity.getFragmentManager().findFragmentByTag("androidx.lifecycle.LifecycleDispatcher.report_fragment_tag");
            findFragmentByTag.getClass();
            ((lc9) findFragmentByTag).a = this.this$0.n;
        }
    }

    @Override // g24, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        activity.getClass();
        qq8 qq8Var = this.this$0;
        int i = qq8Var.b - 1;
        qq8Var.b = i;
        if (i == 0) {
            Handler handler = qq8Var.e;
            handler.getClass();
            handler.postDelayed(qq8Var.h, 700L);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPreCreated(Activity activity, Bundle bundle) {
        activity.getClass();
        oq8.a(activity, new a(this.this$0));
    }

    @Override // g24, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        activity.getClass();
        qq8 qq8Var = this.this$0;
        int i = qq8Var.a - 1;
        qq8Var.a = i;
        if (i == 0 && qq8Var.c) {
            qq8Var.f.e(h46.ON_STOP);
            qq8Var.d = true;
        }
    }
}
