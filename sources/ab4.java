// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class ab4 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ db4 b;

    public /* synthetic */ ab4(db4 db4Var, byte b) {
        this.a = b;
        this.b = db4Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        db4 db4Var = this.b;
        switch (b) {
            case 0:
                if (animator == db4Var.f0) {
                    db4Var.f0 = null;
                    break;
                }
                break;
            case 1:
                if (animator == db4Var.g0) {
                    db4Var.g0 = null;
                    break;
                }
                break;
            case 2:
                if (animator == db4Var.U) {
                    db4Var.U = null;
                    db4Var.T = 0.0f;
                    break;
                }
                break;
            case 3:
                if (animator == db4Var.V) {
                    db4Var.V = null;
                    break;
                }
                break;
            default:
                if (!db4Var.q0) {
                    an.F2(db4Var.M);
                    db4Var.M = null;
                    break;
                }
                break;
        }
    }
}
