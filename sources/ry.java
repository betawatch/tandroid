// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class ry extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ x22 b;

    public /* synthetic */ ry(x22 x22Var, byte b) {
        this.a = b;
        this.b = x22Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        byte b = this.a;
        x22 x22Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = x22Var.y;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    x22Var.y = null;
                    x22Var.E = (byte) 0;
                    break;
                }
                break;
            case 1:
            default:
                super.onAnimationCancel(animator);
                break;
            case 2:
                AnimatorSet animatorSet2 = x22Var.y;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    x22Var.y = null;
                    x22Var.E = (byte) 0;
                    break;
                }
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        nva nvaVar;
        byte b = this.a;
        x22 x22Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = x22Var.y;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    x22Var.y = null;
                    x22Var.E = (byte) 0;
                    pl.e3(new c1(this, (byte) 28));
                }
                es7.e().k(100, 512);
                break;
            case 1:
                if (x22Var.A3 == animator) {
                    x22Var.A3 = null;
                    break;
                }
                break;
            default:
                AnimatorSet animatorSet2 = x22Var.y;
                if (animatorSet2 != null && animatorSet2.equals(animator) && (nvaVar = x22Var.R3) != null && !nvaVar.f) {
                    ko1 ko1Var = x22Var.T3;
                    x22Var.T3 = null;
                    if (ko1Var != null) {
                        ko1Var.run();
                        break;
                    }
                }
                break;
        }
    }
}
