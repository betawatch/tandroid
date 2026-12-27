// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class pd9 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qd9 b;

    public /* synthetic */ pd9(qd9 qd9Var, byte b) {
        this.a = b;
        this.b = qd9Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        byte b = this.a;
        qd9 qd9Var = this.b;
        switch (b) {
            case 1:
                AnimatorSet animatorSet = qd9Var.s;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    qd9Var.s = null;
                    qd9Var.getClass();
                    break;
                }
                break;
            case 2:
                AnimatorSet animatorSet2 = qd9Var.s;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    qd9Var.s = null;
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
        qd9 qd9Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = qd9Var.h;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    qd9Var.h = null;
                }
                q28.e().k(q28.m1, 512);
                break;
            case 1:
                AnimatorSet animatorSet2 = qd9Var.s;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    qd9Var.s = null;
                    if (qd9Var.x) {
                        qd9Var.setLayerType(0, null);
                    }
                }
                q28.e().k(q28.m1, 512);
                break;
            default:
                AnimatorSet animatorSet3 = qd9Var.s;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    qd9Var.s = null;
                    an.h3(new e89(this, (byte) 8));
                }
                q28.e().k(q28.m1, 512);
                break;
        }
    }
}
