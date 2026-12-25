// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class eg8 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ wg8 c;

    public /* synthetic */ eg8(wg8 wg8Var, boolean z, byte b) {
        this.a = b;
        this.c = wg8Var;
        this.b = z;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        byte b = this.a;
        wg8 wg8Var = this.c;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = wg8Var.Q;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    wg8Var.Q = null;
                    break;
                }
                break;
            default:
                AnimatorSet animatorSet2 = wg8Var.Q;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    wg8Var.Q = null;
                    break;
                }
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        boolean z = this.b;
        wg8 wg8Var = this.c;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = wg8Var.Q;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    if (!z) {
                        wg8Var.R.setVisibility(4);
                        break;
                    } else {
                        wg8Var.P.getContentView().setVisibility(4);
                        break;
                    }
                }
                break;
            default:
                AnimatorSet animatorSet2 = wg8Var.Q;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    if (!z) {
                        wg8Var.T.setVisibility(4);
                        break;
                    } else {
                        wg8Var.S.setVisibility(4);
                        break;
                    }
                }
                break;
        }
    }
}
