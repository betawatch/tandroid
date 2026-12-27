// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class pe9 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qe9 b;

    public /* synthetic */ pe9(qe9 qe9Var, byte b) {
        this.a = b;
        this.b = qe9Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        byte b = this.a;
        qe9 qe9Var = this.b;
        switch (b) {
            case 1:
                AnimatorSet animatorSet = qe9Var.s;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    qe9Var.s = null;
                    qe9Var.getClass();
                    break;
                }
                break;
            case 2:
                AnimatorSet animatorSet2 = qe9Var.s;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    qe9Var.s = null;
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
        qe9 qe9Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = qe9Var.h;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    qe9Var.h = null;
                }
                e38.e().k(e38.m1, 512);
                break;
            case 1:
                AnimatorSet animatorSet2 = qe9Var.s;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    qe9Var.s = null;
                    if (qe9Var.x) {
                        qe9Var.setLayerType(0, null);
                    }
                }
                e38.e().k(e38.m1, 512);
                break;
            default:
                AnimatorSet animatorSet3 = qe9Var.s;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    qe9Var.s = null;
                    an.h3(new d99(this, (byte) 8));
                }
                e38.e().k(e38.m1, 512);
                break;
        }
    }
}
