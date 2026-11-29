// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class j54 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ m54 b;

    public /* synthetic */ j54(m54 m54Var, byte b) {
        this.a = b;
        this.b = m54Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        m54 m54Var = this.b;
        switch (b) {
            case 0:
                if (animator == m54Var.c0) {
                    m54Var.c0 = null;
                    break;
                }
                break;
            case 1:
                if (animator == m54Var.d0) {
                    m54Var.d0 = null;
                    break;
                }
                break;
            case 2:
                if (animator == m54Var.R) {
                    m54Var.R = null;
                    m54Var.Q = 0.0f;
                    break;
                }
                break;
            case 3:
                if (animator == m54Var.S) {
                    m54Var.S = null;
                    break;
                }
                break;
            default:
                if (!m54Var.n0) {
                    hm.B2(m54Var.J);
                    m54Var.J = null;
                    break;
                }
                break;
        }
    }
}
