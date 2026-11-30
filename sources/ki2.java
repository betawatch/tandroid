// default package

import android.animation.Animator;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class ki2 implements Animator.AnimatorListener {
    public final /* synthetic */ li2 a;
    public final /* synthetic */ ni2 b;

    public ki2(ni2 ni2Var, li2 li2Var) {
        this.b = ni2Var;
        this.a = li2Var;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
        ni2 ni2Var = this.b;
        li2 li2Var = this.a;
        ni2Var.a(1.0f, li2Var, true);
        li2Var.k = li2Var.e;
        li2Var.l = li2Var.f;
        li2Var.m = li2Var.g;
        li2Var.a((li2Var.j + 1) % li2Var.i.length);
        if (!ni2Var.f) {
            ni2Var.e += 1.0f;
            return;
        }
        ni2Var.f = false;
        animator.cancel();
        animator.setDuration(1332L);
        animator.start();
        if (li2Var.n) {
            li2Var.n = false;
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
