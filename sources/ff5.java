// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class ff5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gf5 b;

    public /* synthetic */ ff5(gf5 gf5Var, byte b) {
        this.a = b;
        this.b = gf5Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        gf5 gf5Var = this.b;
        switch (b) {
            case 0:
                gf5Var.O0 = null;
                gf5Var.E.F = false;
                ee5 ee5Var = gf5Var.F;
                if (ee5Var != null) {
                    if (ee5Var.getParent() != null) {
                        gf5Var.removeView(gf5Var.F);
                        gf5Var.F.e();
                    }
                    gf5Var.F = null;
                    break;
                }
                break;
            case 1:
                super.onAnimationEnd(animator);
                gf5Var.K0 = null;
                gf5Var.J0 = 0.0f;
                gf5Var.invalidate();
                break;
            default:
                gf5Var.C0 = null;
                gf5Var.z0 = 1.0f;
                gf5Var.s0 = 0.0f;
                gf5Var.t0 = 0.0f;
                gf5Var.invalidate();
                break;
        }
    }
}
