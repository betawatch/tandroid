// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class q44 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ t44 b;

    public /* synthetic */ q44(t44 t44Var, byte b) {
        this.a = b;
        this.b = t44Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        t44 t44Var = this.b;
        switch (b) {
            case 0:
                if (animator == t44Var.c0) {
                    t44Var.c0 = null;
                    break;
                }
                break;
            case 1:
                if (animator == t44Var.d0) {
                    t44Var.d0 = null;
                    break;
                }
                break;
            case 2:
                if (animator == t44Var.R) {
                    t44Var.R = null;
                    t44Var.Q = 0.0f;
                    break;
                }
                break;
            case 3:
                if (animator == t44Var.S) {
                    t44Var.S = null;
                    break;
                }
                break;
            default:
                if (!t44Var.n0) {
                    hl.C2(t44Var.J);
                    t44Var.J = null;
                    break;
                }
                break;
        }
    }
}
