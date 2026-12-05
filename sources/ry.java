// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class ry extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ w22 b;

    public /* synthetic */ ry(w22 w22Var, byte b) {
        this.a = b;
        this.b = w22Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        byte b = this.a;
        w22 w22Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = w22Var.y;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    w22Var.y = null;
                    w22Var.E = (byte) 0;
                    break;
                }
                break;
            case 1:
            default:
                super.onAnimationCancel(animator);
                break;
            case 2:
                AnimatorSet animatorSet2 = w22Var.y;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    w22Var.y = null;
                    w22Var.E = (byte) 0;
                    break;
                }
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        axa axaVar;
        byte b = this.a;
        w22 w22Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = w22Var.y;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    w22Var.y = null;
                    w22Var.E = (byte) 0;
                    pl.e3(new c1(this, (byte) 28));
                }
                rt7.e().k(rt7.m1, 512);
                break;
            case 1:
                if (w22Var.A3 == animator) {
                    w22Var.A3 = null;
                    break;
                }
                break;
            default:
                AnimatorSet animatorSet2 = w22Var.y;
                if (animatorSet2 != null && animatorSet2.equals(animator) && (axaVar = w22Var.R3) != null && !axaVar.f) {
                    no1 no1Var = w22Var.T3;
                    w22Var.T3 = null;
                    if (no1Var != null) {
                        no1Var.run();
                        break;
                    }
                }
                break;
        }
    }
}
