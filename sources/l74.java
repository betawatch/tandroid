// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class l74 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o74 b;

    public /* synthetic */ l74(o74 o74Var, byte b) {
        this.a = b;
        this.b = o74Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        o74 o74Var = this.b;
        switch (b) {
            case 0:
                if (animator == o74Var.f0) {
                    o74Var.f0 = null;
                    break;
                }
                break;
            case 1:
                if (animator == o74Var.g0) {
                    o74Var.g0 = null;
                    break;
                }
                break;
            case 2:
                if (animator == o74Var.U) {
                    o74Var.U = null;
                    o74Var.T = 0.0f;
                    break;
                }
                break;
            case 3:
                if (animator == o74Var.V) {
                    o74Var.V = null;
                    break;
                }
                break;
            default:
                if (!o74Var.q0) {
                    nm.F2(o74Var.M);
                    o74Var.M = null;
                    break;
                }
                break;
        }
    }
}
