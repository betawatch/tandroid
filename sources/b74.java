// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class b74 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e74 b;

    public /* synthetic */ b74(e74 e74Var, byte b) {
        this.a = b;
        this.b = e74Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        e74 e74Var = this.b;
        switch (b) {
            case 0:
                if (animator == e74Var.c0) {
                    e74Var.c0 = null;
                    break;
                }
                break;
            case 1:
                if (animator == e74Var.d0) {
                    e74Var.d0 = null;
                    break;
                }
                break;
            case 2:
                if (animator == e74Var.R) {
                    e74Var.R = null;
                    e74Var.Q = 0.0f;
                    break;
                }
                break;
            case 3:
                if (animator == e74Var.S) {
                    e74Var.S = null;
                    break;
                }
                break;
            default:
                if (!e74Var.n0) {
                    bm.E2(e74Var.J);
                    e74Var.J = null;
                    break;
                }
                break;
        }
    }
}
