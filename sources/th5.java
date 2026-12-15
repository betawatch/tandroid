// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class th5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uh5 b;

    public /* synthetic */ th5(uh5 uh5Var, byte b) {
        this.a = b;
        this.b = uh5Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        uh5 uh5Var = this.b;
        switch (b) {
            case 0:
                uh5Var.O0 = null;
                uh5Var.E.F = false;
                tg5 tg5Var = uh5Var.F;
                if (tg5Var != null) {
                    if (tg5Var.getParent() != null) {
                        uh5Var.removeView(uh5Var.F);
                        uh5Var.F.e();
                    }
                    uh5Var.F = null;
                    break;
                }
                break;
            case 1:
                super.onAnimationEnd(animator);
                uh5Var.K0 = null;
                uh5Var.J0 = 0.0f;
                uh5Var.invalidate();
                break;
            default:
                uh5Var.C0 = null;
                uh5Var.z0 = 1.0f;
                uh5Var.s0 = 0.0f;
                uh5Var.t0 = 0.0f;
                uh5Var.invalidate();
                break;
        }
    }
}
