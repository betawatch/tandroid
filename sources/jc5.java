// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class jc5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kc5 b;

    public /* synthetic */ jc5(kc5 kc5Var, byte b) {
        this.a = b;
        this.b = kc5Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        kc5 kc5Var = this.b;
        switch (b) {
            case 0:
                kc5Var.O0 = null;
                kc5Var.E.F = false;
                hb5 hb5Var = kc5Var.F;
                if (hb5Var != null) {
                    if (hb5Var.getParent() != null) {
                        kc5Var.removeView(kc5Var.F);
                        kc5Var.F.e();
                    }
                    kc5Var.F = null;
                    break;
                }
                break;
            case 1:
                super.onAnimationEnd(animator);
                kc5Var.K0 = null;
                kc5Var.J0 = 0.0f;
                kc5Var.invalidate();
                break;
            default:
                kc5Var.C0 = null;
                kc5Var.z0 = 1.0f;
                kc5Var.s0 = 0.0f;
                kc5Var.t0 = 0.0f;
                kc5Var.invalidate();
                break;
        }
    }
}
