// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class pf8 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qf8 b;

    public /* synthetic */ pf8(qf8 qf8Var, byte b) {
        this.a = b;
        this.b = qf8Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        qf8 qf8Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = (AnimatorSet) qf8Var.e;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    qf8Var.e = null;
                    break;
                }
                break;
            case 1:
                AnimatorSet animatorSet2 = (AnimatorSet) qf8Var.e;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    qf8Var.e = null;
                    break;
                }
                break;
            default:
                AnimatorSet animatorSet3 = (AnimatorSet) qf8Var.e;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    qf8Var.e = null;
                    break;
                }
                break;
        }
    }
}
