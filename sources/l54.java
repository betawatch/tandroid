// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class l54 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o54 b;

    public /* synthetic */ l54(o54 o54Var, byte b) {
        this.a = b;
        this.b = o54Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        o54 o54Var = this.b;
        switch (b) {
            case 0:
                if (animator == o54Var.c0) {
                    o54Var.c0 = null;
                    break;
                }
                break;
            case 1:
                if (animator == o54Var.d0) {
                    o54Var.d0 = null;
                    break;
                }
                break;
            case 2:
                if (animator == o54Var.R) {
                    o54Var.R = null;
                    o54Var.Q = 0.0f;
                    break;
                }
                break;
            case 3:
                if (animator == o54Var.S) {
                    o54Var.S = null;
                    break;
                }
                break;
            default:
                if (!o54Var.n0) {
                    gl.C2(o54Var.J);
                    o54Var.J = null;
                    break;
                }
                break;
        }
    }
}
