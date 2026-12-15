// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class gk5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ik5 b;

    public /* synthetic */ gk5(ik5 ik5Var, byte b) {
        this.a = b;
        this.b = ik5Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ik5 ik5Var = this.b;
        switch (b) {
            case 0:
                if (ik5Var.c0 == animator) {
                    ik5Var.c0 = null;
                    ik5Var.b();
                    break;
                }
                break;
            default:
                if (ik5Var.b0 == animator) {
                    ik5Var.b0 = null;
                    break;
                }
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 1:
                hk5 hk5Var = this.b.a0;
                if (hk5Var != null) {
                    ((ck8) hk5Var).a.f0.requestLayout();
                    break;
                }
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }
}
