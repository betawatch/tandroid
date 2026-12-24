// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class ji5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ki5 b;

    public /* synthetic */ ji5(ki5 ki5Var, byte b) {
        this.a = b;
        this.b = ki5Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ki5 ki5Var = this.b;
        switch (b) {
            case 0:
                ki5Var.O0 = null;
                ki5Var.E.F = false;
                jh5 jh5Var = ki5Var.F;
                if (jh5Var != null) {
                    if (jh5Var.getParent() != null) {
                        ki5Var.removeView(ki5Var.F);
                        ki5Var.F.e();
                    }
                    ki5Var.F = null;
                    break;
                }
                break;
            case 1:
                super.onAnimationEnd(animator);
                ki5Var.K0 = null;
                ki5Var.J0 = 0.0f;
                ki5Var.invalidate();
                break;
            default:
                ki5Var.C0 = null;
                ki5Var.z0 = 1.0f;
                ki5Var.s0 = 0.0f;
                ki5Var.t0 = 0.0f;
                ki5Var.invalidate();
                break;
        }
    }
}
