// default package

import android.animation.Animator;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class im2 implements Animator.AnimatorListener {
    public final /* synthetic */ jm2 a;
    public final /* synthetic */ lm2 b;

    public im2(lm2 lm2Var, jm2 jm2Var) {
        this.b = lm2Var;
        this.a = jm2Var;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
        lm2 lm2Var = this.b;
        jm2 jm2Var = this.a;
        lm2Var.a(1.0f, jm2Var, true);
        jm2Var.k = jm2Var.e;
        jm2Var.l = jm2Var.f;
        jm2Var.m = jm2Var.g;
        jm2Var.a((jm2Var.j + 1) % jm2Var.i.length);
        if (!lm2Var.f) {
            lm2Var.e += 1.0f;
            return;
        }
        lm2Var.f = false;
        animator.cancel();
        animator.setDuration(1332L);
        animator.start();
        if (jm2Var.n) {
            jm2Var.n = false;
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
