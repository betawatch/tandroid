// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class t68 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ k78 c;

    public /* synthetic */ t68(k78 k78Var, boolean z, byte b) {
        this.a = b;
        this.c = k78Var;
        this.b = z;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        byte b = this.a;
        k78 k78Var = this.c;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = k78Var.N;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    k78Var.N = null;
                    break;
                }
                break;
            default:
                AnimatorSet animatorSet2 = k78Var.N;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    k78Var.N = null;
                    break;
                }
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        boolean z = this.b;
        k78 k78Var = this.c;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = k78Var.N;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    if (!z) {
                        k78Var.O.setVisibility(4);
                        break;
                    } else {
                        k78Var.M.getContentView().setVisibility(4);
                        break;
                    }
                }
                break;
            default:
                AnimatorSet animatorSet2 = k78Var.N;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    if (!z) {
                        k78Var.Q.setVisibility(4);
                        break;
                    } else {
                        k78Var.P.setVisibility(4);
                        break;
                    }
                }
                break;
        }
    }
}
