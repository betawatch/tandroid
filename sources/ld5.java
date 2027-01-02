// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ld5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uc5 b;
    public final /* synthetic */ nd5 c;

    public /* synthetic */ ld5(nd5 nd5Var, uc5 uc5Var, byte b) {
        this.a = b;
        this.c = nd5Var;
        this.b = uc5Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        nd5 nd5Var = this.c;
        uc5 uc5Var = this.b;
        switch (b) {
            case 0:
                nd5Var.R0 = null;
                uc5Var.I = false;
                uc5 uc5Var2 = nd5Var.I;
                if (uc5Var2 != null) {
                    if (uc5Var2.getParent() != null) {
                        nd5Var.removeView(nd5Var.I);
                        nd5Var.I.e();
                    }
                    nd5Var.I = null;
                    break;
                }
                break;
            case 1:
                nd5Var.y.e();
                nd5Var.r = null;
                uc5Var.r = false;
                if (!nd5Var.b) {
                    nd5Var.d();
                    nd5Var.H = null;
                    nd5Var.d = 0L;
                }
                nd5Var.c = nd5Var.b ? 1.0f : 0.0f;
                nd5Var.j();
                nd5Var.g(false);
                if (!nd5Var.b) {
                    nd5Var.o0.setVisibility(8);
                    nd5Var.p0.setVisibility(8);
                    nd5Var.i0.setVisibility(8);
                    nd5Var.j0.setVisibility(8);
                    break;
                }
                break;
            case 2:
                if (uc5Var.getParent() != null) {
                    nd5Var.removeView(uc5Var);
                    uc5Var.e();
                    break;
                }
                break;
            default:
                if (uc5Var.getParent() != null) {
                    nd5Var.removeView(uc5Var);
                    uc5Var.e();
                    break;
                }
                break;
        }
    }
}
