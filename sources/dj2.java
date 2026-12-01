// default package

import android.animation.Animator;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class dj2 implements Animator.AnimatorListener {
    public final /* synthetic */ ej2 a;
    public final /* synthetic */ gj2 b;

    public dj2(gj2 gj2Var, ej2 ej2Var) {
        this.b = gj2Var;
        this.a = ej2Var;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
        gj2 gj2Var = this.b;
        ej2 ej2Var = this.a;
        gj2Var.a(1.0f, ej2Var, true);
        ej2Var.k = ej2Var.e;
        ej2Var.l = ej2Var.f;
        ej2Var.m = ej2Var.g;
        ej2Var.a((ej2Var.j + 1) % ej2Var.i.length);
        if (!gj2Var.f) {
            gj2Var.e += 1.0f;
            return;
        }
        gj2Var.f = false;
        animator.cancel();
        animator.setDuration(1332L);
        animator.start();
        if (ej2Var.n) {
            ej2Var.n = false;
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
