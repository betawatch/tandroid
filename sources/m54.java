// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class m54 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p54 b;

    public /* synthetic */ m54(p54 p54Var, byte b) {
        this.a = b;
        this.b = p54Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        p54 p54Var = this.b;
        switch (b) {
            case 0:
                if (animator == p54Var.c0) {
                    p54Var.c0 = null;
                    break;
                }
                break;
            case 1:
                if (animator == p54Var.d0) {
                    p54Var.d0 = null;
                    break;
                }
                break;
            case 2:
                if (animator == p54Var.R) {
                    p54Var.R = null;
                    p54Var.Q = 0.0f;
                    break;
                }
                break;
            case 3:
                if (animator == p54Var.S) {
                    p54Var.S = null;
                    break;
                }
                break;
            default:
                if (!p54Var.n0) {
                    gl.C2(p54Var.J);
                    p54Var.J = null;
                    break;
                }
                break;
        }
    }
}
