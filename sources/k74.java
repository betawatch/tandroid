// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class k74 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ n74 b;

    public /* synthetic */ k74(n74 n74Var, byte b) {
        this.a = b;
        this.b = n74Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        n74 n74Var = this.b;
        switch (b) {
            case 0:
                if (animator == n74Var.f0) {
                    n74Var.f0 = null;
                    break;
                }
                break;
            case 1:
                if (animator == n74Var.g0) {
                    n74Var.g0 = null;
                    break;
                }
                break;
            case 2:
                if (animator == n74Var.U) {
                    n74Var.U = null;
                    n74Var.T = 0.0f;
                    break;
                }
                break;
            case 3:
                if (animator == n74Var.V) {
                    n74Var.V = null;
                    break;
                }
                break;
            default:
                if (!n74Var.q0) {
                    nm.F2(n74Var.M);
                    n74Var.M = null;
                    break;
                }
                break;
        }
    }
}
