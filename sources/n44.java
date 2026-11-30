// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class n44 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ q44 b;

    public /* synthetic */ n44(q44 q44Var, byte b) {
        this.a = b;
        this.b = q44Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        q44 q44Var = this.b;
        switch (b) {
            case 0:
                if (animator == q44Var.c0) {
                    q44Var.c0 = null;
                    break;
                }
                break;
            case 1:
                if (animator == q44Var.d0) {
                    q44Var.d0 = null;
                    break;
                }
                break;
            case 2:
                if (animator == q44Var.R) {
                    q44Var.R = null;
                    q44Var.Q = 0.0f;
                    break;
                }
                break;
            case 3:
                if (animator == q44Var.S) {
                    q44Var.S = null;
                    break;
                }
                break;
            default:
                if (!q44Var.n0) {
                    gl.C2(q44Var.J);
                    q44Var.J = null;
                    break;
                }
                break;
        }
    }
}
