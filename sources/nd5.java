// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class nd5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ od5 b;

    public /* synthetic */ nd5(od5 od5Var, byte b) {
        this.a = b;
        this.b = od5Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        od5 od5Var = this.b;
        switch (b) {
            case 0:
                od5Var.O0 = null;
                od5Var.E.F = false;
                mc5 mc5Var = od5Var.F;
                if (mc5Var != null) {
                    if (mc5Var.getParent() != null) {
                        od5Var.removeView(od5Var.F);
                        od5Var.F.e();
                    }
                    od5Var.F = null;
                    break;
                }
                break;
            case 1:
                super.onAnimationEnd(animator);
                od5Var.K0 = null;
                od5Var.J0 = 0.0f;
                od5Var.invalidate();
                break;
            default:
                od5Var.C0 = null;
                od5Var.z0 = 1.0f;
                od5Var.s0 = 0.0f;
                od5Var.t0 = 0.0f;
                od5Var.invalidate();
                break;
        }
    }
}
