// default package

import android.animation.Animator;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class ji2 implements Animator.AnimatorListener {
    public final /* synthetic */ ki2 a;
    public final /* synthetic */ mi2 b;

    public ji2(mi2 mi2Var, ki2 ki2Var) {
        this.b = mi2Var;
        this.a = ki2Var;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
        mi2 mi2Var = this.b;
        ki2 ki2Var = this.a;
        mi2Var.a(1.0f, ki2Var, true);
        ki2Var.k = ki2Var.e;
        ki2Var.l = ki2Var.f;
        ki2Var.m = ki2Var.g;
        ki2Var.a((ki2Var.j + 1) % ki2Var.i.length);
        if (!mi2Var.f) {
            mi2Var.e += 1.0f;
            return;
        }
        mi2Var.f = false;
        animator.cancel();
        animator.setDuration(1332L);
        animator.start();
        if (ki2Var.n) {
            ki2Var.n = false;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        this.b.e = 0.0f;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
    }
}
