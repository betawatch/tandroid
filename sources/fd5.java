// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class fd5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gd5 b;

    public /* synthetic */ fd5(gd5 gd5Var, byte b) {
        this.a = b;
        this.b = gd5Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        gd5 gd5Var = this.b;
        switch (b) {
            case 0:
                gd5Var.O0 = null;
                gd5Var.E.F = false;
                ec5 ec5Var = gd5Var.F;
                if (ec5Var != null) {
                    if (ec5Var.getParent() != null) {
                        gd5Var.removeView(gd5Var.F);
                        gd5Var.F.e();
                    }
                    gd5Var.F = null;
                    break;
                }
                break;
            case 1:
                super.onAnimationEnd(animator);
                gd5Var.K0 = null;
                gd5Var.J0 = 0.0f;
                gd5Var.invalidate();
                break;
            default:
                gd5Var.C0 = null;
                gd5Var.z0 = 1.0f;
                gd5Var.s0 = 0.0f;
                gd5Var.t0 = 0.0f;
                gd5Var.invalidate();
                break;
        }
    }
}
