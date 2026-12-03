// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class g64 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ j64 b;

    public /* synthetic */ g64(j64 j64Var, byte b) {
        this.a = b;
        this.b = j64Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        j64 j64Var = this.b;
        switch (b) {
            case 0:
                if (animator == j64Var.c0) {
                    j64Var.c0 = null;
                    break;
                }
                break;
            case 1:
                if (animator == j64Var.d0) {
                    j64Var.d0 = null;
                    break;
                }
                break;
            case 2:
                if (animator == j64Var.R) {
                    j64Var.R = null;
                    j64Var.Q = 0.0f;
                    break;
                }
                break;
            case 3:
                if (animator == j64Var.S) {
                    j64Var.S = null;
                    break;
                }
                break;
            default:
                if (!j64Var.n0) {
                    ol.C2(j64Var.J);
                    j64Var.J = null;
                    break;
                }
                break;
        }
    }
}
