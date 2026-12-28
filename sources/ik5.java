// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class ik5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kk5 b;

    public /* synthetic */ ik5(kk5 kk5Var, byte b) {
        this.a = b;
        this.b = kk5Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        kk5 kk5Var = this.b;
        switch (b) {
            case 0:
                if (kk5Var.f0 == animator) {
                    kk5Var.f0 = null;
                    kk5Var.b();
                    break;
                }
                break;
            default:
                if (kk5Var.e0 == animator) {
                    kk5Var.e0 = null;
                    break;
                }
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 1:
                jk5 jk5Var = this.b.d0;
                if (jk5Var != null) {
                    ((sj8) jk5Var).a.i0.requestLayout();
                    break;
                }
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }
}
