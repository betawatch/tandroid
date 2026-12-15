// default package

import android.animation.Animator;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class lk2 implements Animator.AnimatorListener {
    public final /* synthetic */ mk2 a;
    public final /* synthetic */ ok2 b;

    public lk2(ok2 ok2Var, mk2 mk2Var) {
        this.b = ok2Var;
        this.a = mk2Var;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
        ok2 ok2Var = this.b;
        mk2 mk2Var = this.a;
        ok2Var.a(1.0f, mk2Var, true);
        mk2Var.k = mk2Var.e;
        mk2Var.l = mk2Var.f;
        mk2Var.m = mk2Var.g;
        mk2Var.a((mk2Var.j + 1) % mk2Var.i.length);
        if (!ok2Var.f) {
            ok2Var.e += 1.0f;
            return;
        }
        ok2Var.f = false;
        animator.cancel();
        animator.setDuration(1332L);
        animator.start();
        if (mk2Var.n) {
            mk2Var.n = false;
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
