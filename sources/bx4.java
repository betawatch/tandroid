// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class bx4 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ex4 b;

    public /* synthetic */ bx4(ex4 ex4Var, byte b) {
        this.a = b;
        this.b = ex4Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ex4 ex4Var = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                ex4Var.b.d = 0.0f;
                ex4Var.e0 = null;
                ex4Var.j(ex4Var.M);
                break;
            case 1:
                super.onAnimationEnd(animator);
                ex4Var.b.d = 0.0f;
                ex4Var.e0 = null;
                ex4Var.j(ex4Var.M);
                break;
            case 2:
                super.onAnimationEnd(animator);
                ex4Var.b.d = 0.0f;
                ex4Var.e0 = null;
                ex4Var.j(ex4Var.M);
                break;
            default:
                super.onAnimationEnd(animator);
                ex4Var.b.d = 0.0f;
                ex4Var.e0 = null;
                ex4Var.j(ex4Var.M);
                break;
        }
    }
}
