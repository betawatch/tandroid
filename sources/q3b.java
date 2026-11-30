// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.RectF;
import android.view.View;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class q3b extends AnimatorListenerAdapter {
    public final /* synthetic */ i89 a;
    public final /* synthetic */ View b;
    public final /* synthetic */ qb6[] c;
    public final /* synthetic */ boolean[] d;
    public final /* synthetic */ RectF e;
    public final /* synthetic */ a1b f;
    public final /* synthetic */ y3b h;

    public q3b(y3b y3bVar, i89 i89Var, View view, qb6[] qb6VarArr, boolean[] zArr, RectF rectF, a1b a1bVar) {
        this.h = y3bVar;
        this.a = i89Var;
        this.b = view;
        this.c = qb6VarArr;
        this.d = zArr;
        this.e = rectF;
        this.f = a1bVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        d46 d46Var;
        y3b y3bVar = this.h;
        t94 t94Var = y3bVar.E1;
        t94Var.setVisibility(4);
        t94Var.setPaused(true);
        i89 i89Var = this.a;
        if (i89Var != null) {
            i89Var.k = true;
        }
        View view = this.b;
        if (view != null) {
            view.invalidate();
        }
        qb6 qb6Var = this.c[0];
        if (qb6Var != null) {
            qb6Var.setDrawStar(true);
        }
        super/*nx0*/.H();
        boolean[] zArr = this.d;
        if (!zArr[0]) {
            zArr[0] = true;
            RectF rectF = this.e;
            LaunchActivity.a0(rectF.centerX(), rectF.centerY(), 1.5f);
            try {
                y3bVar.c.performHapticFeedback(0, 1);
            } catch (Exception unused) {
            }
            a1b a1bVar = this.f;
            if (a1bVar != null) {
                a1bVar.run();
            }
        }
        LaunchActivity launchActivity = LaunchActivity.H1;
        if (launchActivity == null || (d46Var = launchActivity.w0) == null) {
            return;
        }
        d46Var.c(true);
    }
}
