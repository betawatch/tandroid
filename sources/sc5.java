// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class sc5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uc5 b;

    public /* synthetic */ sc5(uc5 uc5Var, byte b) {
        this.a = b;
        this.b = uc5Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        uc5 uc5Var = this.b;
        switch (b) {
            case 0:
                uc5Var.I = false;
                uc5Var.invalidate();
                break;
            case 1:
                tc5 tc5Var = uc5Var.e0;
                float f = uc5Var.c0 ? 0.0f : 1.0f;
                uc5Var.d0 = f;
                tc5Var.setAlpha(f);
                tc5Var.setVisibility(uc5Var.c0 ? 8 : 0);
                uc5Var.a.invalidate();
                break;
            case 2:
                super.onAnimationEnd(animator);
                uc5Var.K0 = null;
                qc5 qc5Var = uc5Var.a;
                qc5Var.setRotationY(0.0f);
                if (!uc5Var.L0) {
                    qc5Var.d.a();
                    break;
                }
                break;
            case 3:
                uc5Var.I = false;
                break;
            default:
                uc5Var.I = false;
                break;
        }
    }
}
