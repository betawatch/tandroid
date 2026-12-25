// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class bq5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dq5 b;

    public /* synthetic */ bq5(dq5 dq5Var, byte b) {
        this.a = b;
        this.b = dq5Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        dq5 dq5Var = this.b;
        switch (b) {
            case 0:
                if (dq5Var.f0 == animator) {
                    dq5Var.f0 = null;
                    dq5Var.b();
                    break;
                }
                break;
            default:
                if (dq5Var.e0 == animator) {
                    dq5Var.e0 = null;
                    break;
                }
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 1:
                cq5 cq5Var = this.b.d0;
                if (cq5Var != null) {
                    ((gr8) cq5Var).a.i0.requestLayout();
                    break;
                }
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }
}
