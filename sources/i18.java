// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class i18 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ j18 b;

    public /* synthetic */ i18(j18 j18Var, byte b) {
        this.a = b;
        this.b = j18Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        j18 j18Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = (AnimatorSet) j18Var.e;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    j18Var.e = null;
                    break;
                }
                break;
            case 1:
                AnimatorSet animatorSet2 = (AnimatorSet) j18Var.e;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    j18Var.e = null;
                    break;
                }
                break;
            default:
                AnimatorSet animatorSet3 = (AnimatorSet) j18Var.e;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    j18Var.e = null;
                    break;
                }
                break;
        }
    }
}
