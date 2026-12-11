// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.RectF;
import android.view.View;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class c8b extends AnimatorListenerAdapter {
    public final /* synthetic */ qc9 a;
    public final /* synthetic */ View b;
    public final /* synthetic */ cf6[] c;
    public final /* synthetic */ boolean[] d;
    public final /* synthetic */ RectF e;
    public final /* synthetic */ k5b f;
    public final /* synthetic */ k8b h;

    public c8b(k8b k8bVar, qc9 qc9Var, View view, cf6[] cf6VarArr, boolean[] zArr, RectF rectF, k5b k5bVar) {
        this.h = k8bVar;
        this.a = qc9Var;
        this.b = view;
        this.c = cf6VarArr;
        this.d = zArr;
        this.e = rectF;
        this.f = k5bVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        o76 o76Var;
        k8b k8bVar = this.h;
        pb4 pb4Var = k8bVar.A1;
        pb4Var.setVisibility(4);
        pb4Var.setPaused(true);
        qc9 qc9Var = this.a;
        if (qc9Var != null) {
            qc9Var.k = true;
        }
        View view = this.b;
        if (view != null) {
            view.invalidate();
        }
        cf6 cf6Var = this.c[0];
        if (cf6Var != null) {
            cf6Var.setDrawStar(true);
        }
        super/*vy0*/.E();
        boolean[] zArr = this.d;
        if (!zArr[0]) {
            zArr[0] = true;
            RectF rectF = this.e;
            LaunchActivity.a0(rectF.centerX(), rectF.centerY(), 1.5f);
            try {
                k8bVar.c.performHapticFeedback(0, 1);
            } catch (Exception unused) {
            }
            k5b k5bVar = this.f;
            if (k5bVar != null) {
                k5bVar.run();
            }
        }
        LaunchActivity launchActivity = LaunchActivity.I1;
        if (launchActivity == null || (o76Var = launchActivity.w0) == null) {
            return;
        }
        o76Var.c(true);
    }
}
