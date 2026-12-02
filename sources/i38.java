// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class i38 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ j38 b;

    public /* synthetic */ i38(j38 j38Var, byte b) {
        this.a = b;
        this.b = j38Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        j38 j38Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = (AnimatorSet) j38Var.e;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    j38Var.e = null;
                    break;
                }
                break;
            case 1:
                AnimatorSet animatorSet2 = (AnimatorSet) j38Var.e;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    j38Var.e = null;
                    break;
                }
                break;
            default:
                AnimatorSet animatorSet3 = (AnimatorSet) j38Var.e;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    j38Var.e = null;
                    break;
                }
                break;
        }
    }
}
