// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class h64 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ k64 b;

    public /* synthetic */ h64(k64 k64Var, byte b) {
        this.a = b;
        this.b = k64Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        k64 k64Var = this.b;
        switch (b) {
            case 0:
                if (animator == k64Var.c0) {
                    k64Var.c0 = null;
                    break;
                }
                break;
            case 1:
                if (animator == k64Var.d0) {
                    k64Var.d0 = null;
                    break;
                }
                break;
            case 2:
                if (animator == k64Var.R) {
                    k64Var.R = null;
                    k64Var.Q = 0.0f;
                    break;
                }
                break;
            case 3:
                if (animator == k64Var.S) {
                    k64Var.S = null;
                    break;
                }
                break;
            default:
                if (!k64Var.n0) {
                    pl.D2(k64Var.J);
                    k64Var.J = null;
                    break;
                }
                break;
        }
    }
}
