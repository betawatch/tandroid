// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class s39 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ t39 b;

    public /* synthetic */ s39(t39 t39Var, byte b) {
        this.a = b;
        this.b = t39Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        byte b = this.a;
        t39 t39Var = this.b;
        switch (b) {
            case 1:
                AnimatorSet animatorSet = t39Var.s;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    t39Var.s = null;
                    t39Var.getClass();
                    break;
                }
                break;
            case 2:
                AnimatorSet animatorSet2 = t39Var.s;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    t39Var.s = null;
                    break;
                }
                break;
            default:
                super.onAnimationCancel(animator);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        t39 t39Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = t39Var.h;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    t39Var.h = null;
                }
                rt7.e().k(rt7.m1, 512);
                break;
            case 1:
                AnimatorSet animatorSet2 = t39Var.s;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    t39Var.s = null;
                    if (t39Var.x) {
                        t39Var.setLayerType(0, null);
                    }
                }
                rt7.e().k(rt7.m1, 512);
                break;
            default:
                AnimatorSet animatorSet3 = t39Var.s;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    t39Var.s = null;
                    pl.e3(new vj8(this, (byte) 27));
                }
                rt7.e().k(rt7.m1, 512);
                break;
        }
    }
}
