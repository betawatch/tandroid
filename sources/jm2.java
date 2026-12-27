// default package

import android.animation.Animator;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class jm2 implements Animator.AnimatorListener {
    public final /* synthetic */ km2 a;
    public final /* synthetic */ mm2 b;

    public jm2(mm2 mm2Var, km2 km2Var) {
        this.b = mm2Var;
        this.a = km2Var;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
        mm2 mm2Var = this.b;
        km2 km2Var = this.a;
        mm2Var.a(1.0f, km2Var, true);
        km2Var.k = km2Var.e;
        km2Var.l = km2Var.f;
        km2Var.m = km2Var.g;
        km2Var.a((km2Var.j + 1) % km2Var.i.length);
        if (!mm2Var.f) {
            mm2Var.e += 1.0f;
            return;
        }
        mm2Var.f = false;
        animator.cancel();
        animator.setDuration(1332L);
        animator.start();
        if (km2Var.n) {
            km2Var.n = false;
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
