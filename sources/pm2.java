// default package

import android.animation.Animator;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class pm2 implements Animator.AnimatorListener {
    public final /* synthetic */ qm2 a;
    public final /* synthetic */ sm2 b;

    public pm2(sm2 sm2Var, qm2 qm2Var) {
        this.b = sm2Var;
        this.a = qm2Var;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
        sm2 sm2Var = this.b;
        qm2 qm2Var = this.a;
        sm2Var.a(1.0f, qm2Var, true);
        qm2Var.k = qm2Var.e;
        qm2Var.l = qm2Var.f;
        qm2Var.m = qm2Var.g;
        qm2Var.a((qm2Var.j + 1) % qm2Var.i.length);
        if (!sm2Var.f) {
            sm2Var.e += 1.0f;
            return;
        }
        sm2Var.f = false;
        animator.cancel();
        animator.setDuration(1332L);
        animator.start();
        if (qm2Var.n) {
            qm2Var.n = false;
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
