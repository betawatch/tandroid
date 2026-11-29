// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class nf5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pf5 b;

    public /* synthetic */ nf5(pf5 pf5Var, byte b) {
        this.a = b;
        this.b = pf5Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        pf5 pf5Var = this.b;
        switch (b) {
            case 0:
                if (pf5Var.c0 == animator) {
                    pf5Var.c0 = null;
                    pf5Var.b();
                    break;
                }
                break;
            default:
                if (pf5Var.b0 == animator) {
                    pf5Var.b0 = null;
                    break;
                }
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 1:
                of5 of5Var = this.b.a0;
                if (of5Var != null) {
                    ((sd8) of5Var).a.f0.requestLayout();
                    break;
                }
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }
}
