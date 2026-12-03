// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class ph5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rh5 b;

    public /* synthetic */ ph5(rh5 rh5Var, byte b) {
        this.a = b;
        this.b = rh5Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        rh5 rh5Var = this.b;
        switch (b) {
            case 0:
                if (rh5Var.c0 == animator) {
                    rh5Var.c0 = null;
                    rh5Var.b();
                    break;
                }
                break;
            default:
                if (rh5Var.b0 == animator) {
                    rh5Var.b0 = null;
                    break;
                }
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 1:
                qh5 qh5Var = this.b.a0;
                if (qh5Var != null) {
                    ((lg8) qh5Var).a.f0.requestLayout();
                    break;
                }
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }
}
