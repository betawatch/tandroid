// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class d74 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ g74 b;

    public /* synthetic */ d74(g74 g74Var, byte b) {
        this.a = b;
        this.b = g74Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        g74 g74Var = this.b;
        switch (b) {
            case 0:
                if (animator == g74Var.c0) {
                    g74Var.c0 = null;
                    break;
                }
                break;
            case 1:
                if (animator == g74Var.d0) {
                    g74Var.d0 = null;
                    break;
                }
                break;
            case 2:
                if (animator == g74Var.R) {
                    g74Var.R = null;
                    g74Var.Q = 0.0f;
                    break;
                }
                break;
            case 3:
                if (animator == g74Var.S) {
                    g74Var.S = null;
                    break;
                }
                break;
            default:
                if (!g74Var.n0) {
                    bm.E2(g74Var.J);
                    g74Var.J = null;
                    break;
                }
                break;
        }
    }
}
