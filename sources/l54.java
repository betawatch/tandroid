// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
