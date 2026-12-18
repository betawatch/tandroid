// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class rm5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sm5 b;

    public /* synthetic */ rm5(sm5 sm5Var, byte b) {
        this.a = b;
        this.b = sm5Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        sm5 sm5Var = this.b;
        switch (b) {
            case 0:
                sm5Var.R0 = null;
                sm5Var.H.I = false;
                rl5 rl5Var = sm5Var.I;
                if (rl5Var != null) {
                    if (rl5Var.getParent() != null) {
                        sm5Var.removeView(sm5Var.I);
                        sm5Var.I.e();
                    }
                    sm5Var.I = null;
                    break;
                }
                break;
            case 1:
                super.onAnimationEnd(animator);
                sm5Var.N0 = null;
                sm5Var.M0 = 0.0f;
                sm5Var.invalidate();
                break;
            default:
                sm5Var.F0 = null;
                sm5Var.C0 = 1.0f;
                sm5Var.v0 = 0.0f;
                sm5Var.w0 = 0.0f;
                sm5Var.invalidate();
                break;
        }
    }
}
