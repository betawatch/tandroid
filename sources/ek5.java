// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class ek5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gk5 b;

    public /* synthetic */ ek5(gk5 gk5Var, byte b) {
        this.a = b;
        this.b = gk5Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        gk5 gk5Var = this.b;
        switch (b) {
            case 0:
                if (gk5Var.c0 == animator) {
                    gk5Var.c0 = null;
                    gk5Var.b();
                    break;
                }
                break;
            default:
                if (gk5Var.b0 == animator) {
                    gk5Var.b0 = null;
                    break;
                }
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 1:
                fk5 fk5Var = this.b.a0;
                if (fk5Var != null) {
                    ((ak8) fk5Var).a.f0.requestLayout();
                    break;
                }
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }
}
