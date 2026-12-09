// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class o64 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ r64 b;

    public /* synthetic */ o64(r64 r64Var, byte b) {
        this.a = b;
        this.b = r64Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        r64 r64Var = this.b;
        switch (b) {
            case 0:
                if (animator == r64Var.c0) {
                    r64Var.c0 = null;
                    break;
                }
                break;
            case 1:
                if (animator == r64Var.d0) {
                    r64Var.d0 = null;
                    break;
                }
                break;
            case 2:
                if (animator == r64Var.R) {
                    r64Var.R = null;
                    r64Var.Q = 0.0f;
                    break;
                }
                break;
            case 3:
                if (animator == r64Var.S) {
                    r64Var.S = null;
                    break;
                }
                break;
            default:
                if (!r64Var.n0) {
                    bm.E2(r64Var.J);
                    r64Var.J = null;
                    break;
                }
                break;
        }
    }
}
