// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class gb4 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jb4 b;

    public /* synthetic */ gb4(jb4 jb4Var, byte b) {
        this.a = b;
        this.b = jb4Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        jb4 jb4Var = this.b;
        switch (b) {
            case 0:
                if (animator == jb4Var.f0) {
                    jb4Var.f0 = null;
                    break;
                }
                break;
            case 1:
                if (animator == jb4Var.g0) {
                    jb4Var.g0 = null;
                    break;
                }
                break;
            case 2:
                if (animator == jb4Var.U) {
                    jb4Var.U = null;
                    jb4Var.T = 0.0f;
                    break;
                }
                break;
            case 3:
                if (animator == jb4Var.V) {
                    jb4Var.V = null;
                    break;
                }
                break;
            default:
                if (!jb4Var.q0) {
                    cn.F2(jb4Var.M);
                    jb4Var.M = null;
                    break;
                }
                break;
        }
    }
}
