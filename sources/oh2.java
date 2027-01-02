// default package

import android.animation.Animator;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class oh2 implements Animator.AnimatorListener {
    public final /* synthetic */ ph2 a;
    public final /* synthetic */ rh2 b;

    public oh2(rh2 rh2Var, ph2 ph2Var) {
        this.b = rh2Var;
        this.a = ph2Var;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
        rh2 rh2Var = this.b;
        ph2 ph2Var = this.a;
        rh2Var.a(1.0f, ph2Var, true);
        ph2Var.k = ph2Var.e;
        ph2Var.l = ph2Var.f;
        ph2Var.m = ph2Var.g;
        ph2Var.a((ph2Var.j + 1) % ph2Var.i.length);
        if (!rh2Var.f) {
            rh2Var.e += 1.0f;
            return;
        }
        rh2Var.f = false;
        animator.cancel();
        animator.setDuration(1332L);
        animator.start();
        if (ph2Var.n) {
            ph2Var.n = false;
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
