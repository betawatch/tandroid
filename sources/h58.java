// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class h58 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ i58 b;

    public /* synthetic */ h58(i58 i58Var, byte b) {
        this.a = b;
        this.b = i58Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        i58 i58Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = (AnimatorSet) i58Var.e;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    i58Var.e = null;
                    break;
                }
                break;
            case 1:
                AnimatorSet animatorSet2 = (AnimatorSet) i58Var.e;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    i58Var.e = null;
                    break;
                }
                break;
            default:
                AnimatorSet animatorSet3 = (AnimatorSet) i58Var.e;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    i58Var.e = null;
                    break;
                }
                break;
        }
    }
}
