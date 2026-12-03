// default package

import android.animation.Animator;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class rj2 implements Animator.AnimatorListener {
    public final /* synthetic */ sj2 a;
    public final /* synthetic */ uj2 b;

    public rj2(uj2 uj2Var, sj2 sj2Var) {
        this.b = uj2Var;
        this.a = sj2Var;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
        uj2 uj2Var = this.b;
        sj2 sj2Var = this.a;
        uj2Var.a(1.0f, sj2Var, true);
        sj2Var.k = sj2Var.e;
        sj2Var.l = sj2Var.f;
        sj2Var.m = sj2Var.g;
        sj2Var.a((sj2Var.j + 1) % sj2Var.i.length);
        if (!uj2Var.f) {
            uj2Var.e += 1.0f;
            return;
        }
        uj2Var.f = false;
        animator.cancel();
        animator.setDuration(1332L);
        animator.start();
        if (sj2Var.n) {
            sj2Var.n = false;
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
