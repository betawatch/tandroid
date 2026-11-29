// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class pz8 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qz8 b;

    public /* synthetic */ pz8(qz8 qz8Var, byte b) {
        this.a = b;
        this.b = qz8Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        byte b = this.a;
        qz8 qz8Var = this.b;
        switch (b) {
            case 1:
                AnimatorSet animatorSet = qz8Var.s;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    qz8Var.s = null;
                    qz8Var.getClass();
                    break;
                }
                break;
            case 2:
                AnimatorSet animatorSet2 = qz8Var.s;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    qz8Var.s = null;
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
        qz8 qz8Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = qz8Var.h;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    qz8Var.h = null;
                }
                op7.e().k(100, 512);
                break;
            case 1:
                AnimatorSet animatorSet2 = qz8Var.s;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    qz8Var.s = null;
                    if (qz8Var.x) {
                        qz8Var.setLayerType(0, null);
                    }
                }
                op7.e().k(100, 512);
                break;
            default:
                AnimatorSet animatorSet3 = qz8Var.s;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    qz8Var.s = null;
                    hm.c3(new aj8(this, (byte) 20));
                }
                op7.e().k(100, 512);
                break;
        }
    }
}
