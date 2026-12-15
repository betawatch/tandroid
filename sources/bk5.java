// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class bk5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dk5 b;

    public /* synthetic */ bk5(dk5 dk5Var, byte b) {
        this.a = b;
        this.b = dk5Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        dk5 dk5Var = this.b;
        switch (b) {
            case 0:
                if (dk5Var.c0 == animator) {
                    dk5Var.c0 = null;
                    dk5Var.b();
                    break;
                }
                break;
            default:
                if (dk5Var.b0 == animator) {
                    dk5Var.b0 = null;
                    break;
                }
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 1:
                ck5 ck5Var = this.b.a0;
                if (ck5Var != null) {
                    ((wj8) ck5Var).a.f0.requestLayout();
                    break;
                }
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }
}
