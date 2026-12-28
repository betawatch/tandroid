// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class d98 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ u98 c;

    public /* synthetic */ d98(u98 u98Var, boolean z, byte b) {
        this.a = b;
        this.c = u98Var;
        this.b = z;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        byte b = this.a;
        u98 u98Var = this.c;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = u98Var.Q;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    u98Var.Q = null;
                    break;
                }
                break;
            default:
                AnimatorSet animatorSet2 = u98Var.Q;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    u98Var.Q = null;
                    break;
                }
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        boolean z = this.b;
        u98 u98Var = this.c;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = u98Var.Q;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    if (!z) {
                        u98Var.R.setVisibility(4);
                        break;
                    } else {
                        u98Var.P.getContentView().setVisibility(4);
                        break;
                    }
                }
                break;
            default:
                AnimatorSet animatorSet2 = u98Var.Q;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    if (!z) {
                        u98Var.T.setVisibility(4);
                        break;
                    } else {
                        u98Var.S.setVisibility(4);
                        break;
                    }
                }
                break;
        }
    }
}
