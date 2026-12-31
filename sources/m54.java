// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class m54 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p54 b;

    public /* synthetic */ m54(p54 p54Var, byte b) {
        this.a = b;
        this.b = p54Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        p54 p54Var = this.b;
        switch (b) {
            case 0:
                if (animator == p54Var.f0) {
                    p54Var.f0 = null;
                    break;
                }
                break;
            case 1:
                if (animator == p54Var.g0) {
                    p54Var.g0 = null;
                    break;
                }
                break;
            case 2:
                if (animator == p54Var.U) {
                    p54Var.U = null;
                    p54Var.T = 0.0f;
                    break;
                }
                break;
            case 3:
                if (animator == p54Var.V) {
                    p54Var.V = null;
                    break;
                }
                break;
            default:
                if (!p54Var.q0) {
                    pm.F2(p54Var.M);
                    p54Var.M = null;
                    break;
                }
                break;
        }
    }
}
