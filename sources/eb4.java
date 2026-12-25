// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class eb4 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hb4 b;

    public /* synthetic */ eb4(hb4 hb4Var, byte b) {
        this.a = b;
        this.b = hb4Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        hb4 hb4Var = this.b;
        switch (b) {
            case 0:
                if (animator == hb4Var.f0) {
                    hb4Var.f0 = null;
                    break;
                }
                break;
            case 1:
                if (animator == hb4Var.g0) {
                    hb4Var.g0 = null;
                    break;
                }
                break;
            case 2:
                if (animator == hb4Var.U) {
                    hb4Var.U = null;
                    hb4Var.T = 0.0f;
                    break;
                }
                break;
            case 3:
                if (animator == hb4Var.V) {
                    hb4Var.V = null;
                    break;
                }
                break;
            default:
                if (!hb4Var.q0) {
                    cn.F2(hb4Var.M);
                    hb4Var.M = null;
                    break;
                }
                break;
        }
    }
}
