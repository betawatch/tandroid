// default package

import android.animation.Animator;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class ol2 implements Animator.AnimatorListener {
    public final /* synthetic */ pl2 a;
    public final /* synthetic */ rl2 b;

    public ol2(rl2 rl2Var, pl2 pl2Var) {
        this.b = rl2Var;
        this.a = pl2Var;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
        rl2 rl2Var = this.b;
        pl2 pl2Var = this.a;
        rl2Var.a(1.0f, pl2Var, true);
        pl2Var.k = pl2Var.e;
        pl2Var.l = pl2Var.f;
        pl2Var.m = pl2Var.g;
        pl2Var.a((pl2Var.j + 1) % pl2Var.i.length);
        if (!rl2Var.f) {
            rl2Var.e += 1.0f;
            return;
        }
        rl2Var.f = false;
        animator.cancel();
        animator.setDuration(1332L);
        animator.start();
        if (pl2Var.n) {
            pl2Var.n = false;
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
