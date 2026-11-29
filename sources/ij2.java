// default package

import android.animation.Animator;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class ij2 implements Animator.AnimatorListener {
    public final /* synthetic */ jj2 a;
    public final /* synthetic */ lj2 b;

    public ij2(lj2 lj2Var, jj2 jj2Var) {
        this.b = lj2Var;
        this.a = jj2Var;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
        lj2 lj2Var = this.b;
        jj2 jj2Var = this.a;
        lj2Var.a(1.0f, jj2Var, true);
        jj2Var.k = jj2Var.e;
        jj2Var.l = jj2Var.f;
        jj2Var.m = jj2Var.g;
        jj2Var.a((jj2Var.j + 1) % jj2Var.i.length);
        if (!lj2Var.f) {
            lj2Var.e += 1.0f;
            return;
        }
        lj2Var.f = false;
        animator.cancel();
        animator.setDuration(1332L);
        animator.start();
        if (jj2Var.n) {
            jj2Var.n = false;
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
