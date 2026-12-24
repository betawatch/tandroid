// default package

import android.animation.Animator;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class rm2 implements Animator.AnimatorListener {
    public final /* synthetic */ sm2 a;
    public final /* synthetic */ um2 b;

    public rm2(um2 um2Var, sm2 sm2Var) {
        this.b = um2Var;
        this.a = sm2Var;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
        um2 um2Var = this.b;
        sm2 sm2Var = this.a;
        um2Var.a(1.0f, sm2Var, true);
        sm2Var.k = sm2Var.e;
        sm2Var.l = sm2Var.f;
        sm2Var.m = sm2Var.g;
        sm2Var.a((sm2Var.j + 1) % sm2Var.i.length);
        if (!um2Var.f) {
            um2Var.e += 1.0f;
            return;
        }
        um2Var.f = false;
        animator.cancel();
        animator.setDuration(1332L);
        animator.start();
        if (sm2Var.n) {
            sm2Var.n = false;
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
