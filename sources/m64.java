// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class m64 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p64 b;

    public /* synthetic */ m64(p64 p64Var, byte b) {
        this.a = b;
        this.b = p64Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        p64 p64Var = this.b;
        switch (b) {
            case 0:
                if (animator == p64Var.c0) {
                    p64Var.c0 = null;
                    break;
                }
                break;
            case 1:
                if (animator == p64Var.d0) {
                    p64Var.d0 = null;
                    break;
                }
                break;
            case 2:
                if (animator == p64Var.R) {
                    p64Var.R = null;
                    p64Var.Q = 0.0f;
                    break;
                }
                break;
            case 3:
                if (animator == p64Var.S) {
                    p64Var.S = null;
                    break;
                }
                break;
            default:
                if (!p64Var.n0) {
                    am.E2(p64Var.J);
                    p64Var.J = null;
                    break;
                }
                break;
        }
    }
}
