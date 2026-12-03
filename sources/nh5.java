// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class nh5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ph5 b;

    public /* synthetic */ nh5(ph5 ph5Var, byte b) {
        this.a = b;
        this.b = ph5Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ph5 ph5Var = this.b;
        switch (b) {
            case 0:
                if (ph5Var.c0 == animator) {
                    ph5Var.c0 = null;
                    ph5Var.b();
                    break;
                }
                break;
            default:
                if (ph5Var.b0 == animator) {
                    ph5Var.b0 = null;
                    break;
                }
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 1:
                oh5 oh5Var = this.b.a0;
                if (oh5Var != null) {
                    ((kg8) oh5Var).a.f0.requestLayout();
                    break;
                }
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }
}
