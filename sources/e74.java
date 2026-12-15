// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class e74 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ h74 b;

    public /* synthetic */ e74(h74 h74Var, byte b) {
        this.a = b;
        this.b = h74Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        h74 h74Var = this.b;
        switch (b) {
            case 0:
                if (animator == h74Var.c0) {
                    h74Var.c0 = null;
                    break;
                }
                break;
            case 1:
                if (animator == h74Var.d0) {
                    h74Var.d0 = null;
                    break;
                }
                break;
            case 2:
                if (animator == h74Var.R) {
                    h74Var.R = null;
                    h74Var.Q = 0.0f;
                    break;
                }
                break;
            case 3:
                if (animator == h74Var.S) {
                    h74Var.S = null;
                    break;
                }
                break;
            default:
                if (!h74Var.n0) {
                    bm.E2(h74Var.J);
                    h74Var.J = null;
                    break;
                }
                break;
        }
    }
}
