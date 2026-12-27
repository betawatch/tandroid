// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class pe8 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qe8 b;

    public /* synthetic */ pe8(qe8 qe8Var, byte b) {
        this.a = b;
        this.b = qe8Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        qe8 qe8Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = (AnimatorSet) qe8Var.e;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    qe8Var.e = null;
                    break;
                }
                break;
            case 1:
                AnimatorSet animatorSet2 = (AnimatorSet) qe8Var.e;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    qe8Var.e = null;
                    break;
                }
                break;
            default:
                AnimatorSet animatorSet3 = (AnimatorSet) qe8Var.e;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    qe8Var.e = null;
                    break;
                }
                break;
        }
    }
}
