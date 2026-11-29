// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class s28 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ j38 c;

    public /* synthetic */ s28(j38 j38Var, boolean z, byte b) {
        this.a = b;
        this.c = j38Var;
        this.b = z;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        byte b = this.a;
        j38 j38Var = this.c;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = j38Var.N;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    j38Var.N = null;
                    break;
                }
                break;
            default:
                AnimatorSet animatorSet2 = j38Var.N;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    j38Var.N = null;
                    break;
                }
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        boolean z = this.b;
        j38 j38Var = this.c;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = j38Var.N;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    if (!z) {
                        j38Var.O.setVisibility(4);
                        break;
                    } else {
                        j38Var.M.getContentView().setVisibility(4);
                        break;
                    }
                }
                break;
            default:
                AnimatorSet animatorSet2 = j38Var.N;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    if (!z) {
                        j38Var.Q.setVisibility(4);
                        break;
                    } else {
                        j38Var.P.setVisibility(4);
                        break;
                    }
                }
                break;
        }
    }
}
