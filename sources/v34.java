// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class v34 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ y34 b;

    public /* synthetic */ v34(y34 y34Var, byte b) {
        this.a = b;
        this.b = y34Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        y34 y34Var = this.b;
        switch (b) {
            case 0:
                if (animator == y34Var.f0) {
                    y34Var.f0 = null;
                    break;
                }
                break;
            case 1:
                if (animator == y34Var.g0) {
                    y34Var.g0 = null;
                    break;
                }
                break;
            case 2:
                if (animator == y34Var.U) {
                    y34Var.U = null;
                    y34Var.T = 0.0f;
                    break;
                }
                break;
            case 3:
                if (animator == y34Var.V) {
                    y34Var.V = null;
                    break;
                }
                break;
            default:
                if (!y34Var.q0) {
                    pm.F2(y34Var.M);
                    y34Var.M = null;
                    break;
                }
                break;
        }
    }
}
