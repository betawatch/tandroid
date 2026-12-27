// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.RectF;
import android.view.View;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class fjb extends AnimatorListenerAdapter {
    public final /* synthetic */ hm9 a;
    public final /* synthetic */ View b;
    public final /* synthetic */ jm6[] c;
    public final /* synthetic */ boolean[] d;
    public final /* synthetic */ RectF e;
    public final /* synthetic */ ogb f;
    public final /* synthetic */ njb h;

    public fjb(njb njbVar, hm9 hm9Var, View view, jm6[] jm6VarArr, boolean[] zArr, RectF rectF, ogb ogbVar) {
        this.h = njbVar;
        this.a = hm9Var;
        this.b = view;
        this.c = jm6VarArr;
        this.d = zArr;
        this.e = rectF;
        this.f = ogbVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        ve6 ve6Var;
        njb njbVar = this.h;
        qg4 qg4Var = njbVar.D1;
        qg4Var.setVisibility(4);
        qg4Var.setPaused(true);
        hm9 hm9Var = this.a;
        if (hm9Var != null) {
            hm9Var.k = true;
        }
        View view = this.b;
        if (view != null) {
            view.invalidate();
        }
        jm6 jm6Var = this.c[0];
        if (jm6Var != null) {
            jm6Var.setDrawStar(true);
        }
        super/*d01*/.C();
        boolean[] zArr = this.d;
        if (!zArr[0]) {
            zArr[0] = true;
            RectF rectF = this.e;
            LaunchActivity.b0(rectF.centerX(), rectF.centerY(), 1.5f);
            try {
                njbVar.c.performHapticFeedback(0, 1);
            } catch (Exception unused) {
            }
            ogb ogbVar = this.f;
            if (ogbVar != null) {
                ogbVar.run();
            }
        }
        LaunchActivity launchActivity = LaunchActivity.N1;
        if (launchActivity == null || (ve6Var = launchActivity.z0) == null) {
            return;
        }
        ve6Var.c(true);
    }
}
