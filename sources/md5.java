// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class md5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nd5 b;

    public /* synthetic */ md5(nd5 nd5Var, byte b) {
        this.a = b;
        this.b = nd5Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        nd5 nd5Var = this.b;
        switch (b) {
            case 0:
                nd5Var.R0 = null;
                nd5Var.H.I = false;
                uc5 uc5Var = nd5Var.I;
                if (uc5Var != null) {
                    if (uc5Var.getParent() != null) {
                        nd5Var.removeView(nd5Var.I);
                        nd5Var.I.e();
                    }
                    nd5Var.I = null;
                    break;
                }
                break;
            case 1:
                super.onAnimationEnd(animator);
                nd5Var.N0 = null;
                nd5Var.M0 = 0.0f;
                nd5Var.invalidate();
                break;
            default:
                nd5Var.F0 = null;
                nd5Var.C0 = 1.0f;
                nd5Var.v0 = 0.0f;
                nd5Var.w0 = 0.0f;
                nd5Var.invalidate();
                break;
        }
    }
}
