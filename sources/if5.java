// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class if5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jf5 b;

    public /* synthetic */ if5(jf5 jf5Var, byte b) {
        this.a = b;
        this.b = jf5Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        jf5 jf5Var = this.b;
        switch (b) {
            case 0:
                jf5Var.R0 = null;
                jf5Var.H.I = false;
                qe5 qe5Var = jf5Var.I;
                if (qe5Var != null) {
                    if (qe5Var.getParent() != null) {
                        jf5Var.removeView(jf5Var.I);
                        jf5Var.I.e();
                    }
                    jf5Var.I = null;
                    break;
                }
                break;
            case 1:
                super.onAnimationEnd(animator);
                jf5Var.N0 = null;
                jf5Var.M0 = 0.0f;
                jf5Var.invalidate();
                break;
            default:
                jf5Var.F0 = null;
                jf5Var.C0 = 1.0f;
                jf5Var.v0 = 0.0f;
                jf5Var.w0 = 0.0f;
                jf5Var.invalidate();
                break;
        }
    }
}
