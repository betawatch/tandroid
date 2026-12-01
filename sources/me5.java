// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class me5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ne5 b;

    public /* synthetic */ me5(ne5 ne5Var, byte b) {
        this.a = b;
        this.b = ne5Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ne5 ne5Var = this.b;
        switch (b) {
            case 0:
                ne5Var.O0 = null;
                ne5Var.E.F = false;
                ld5 ld5Var = ne5Var.F;
                if (ld5Var != null) {
                    if (ld5Var.getParent() != null) {
                        ne5Var.removeView(ne5Var.F);
                        ne5Var.F.e();
                    }
                    ne5Var.F = null;
                    break;
                }
                break;
            case 1:
                super.onAnimationEnd(animator);
                ne5Var.K0 = null;
                ne5Var.J0 = 0.0f;
                ne5Var.invalidate();
                break;
            default:
                ne5Var.C0 = null;
                ne5Var.z0 = 1.0f;
                ne5Var.s0 = 0.0f;
                ne5Var.t0 = 0.0f;
                ne5Var.invalidate();
                break;
        }
    }
}
