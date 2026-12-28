// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class u78 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ v78 b;

    public /* synthetic */ u78(v78 v78Var, byte b) {
        this.a = b;
        this.b = v78Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        v78 v78Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = (AnimatorSet) v78Var.e;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    v78Var.e = null;
                    break;
                }
                break;
            case 1:
                AnimatorSet animatorSet2 = (AnimatorSet) v78Var.e;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    v78Var.e = null;
                    break;
                }
                break;
            default:
                AnimatorSet animatorSet3 = (AnimatorSet) v78Var.e;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    v78Var.e = null;
                    break;
                }
                break;
        }
    }
}
