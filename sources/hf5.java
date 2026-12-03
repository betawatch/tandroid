// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class hf5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ if5 b;

    public /* synthetic */ hf5(if5 if5Var, byte b) {
        this.a = b;
        this.b = if5Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        if5 if5Var = this.b;
        switch (b) {
            case 0:
                if5Var.O0 = null;
                if5Var.E.F = false;
                ge5 ge5Var = if5Var.F;
                if (ge5Var != null) {
                    if (ge5Var.getParent() != null) {
                        if5Var.removeView(if5Var.F);
                        if5Var.F.e();
                    }
                    if5Var.F = null;
                    break;
                }
                break;
            case 1:
                super.onAnimationEnd(animator);
                if5Var.K0 = null;
                if5Var.J0 = 0.0f;
                if5Var.invalidate();
                break;
            default:
                if5Var.C0 = null;
                if5Var.z0 = 1.0f;
                if5Var.s0 = 0.0f;
                if5Var.t0 = 0.0f;
                if5Var.invalidate();
                break;
        }
    }
}
