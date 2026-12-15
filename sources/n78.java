// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class n78 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o78 b;

    public /* synthetic */ n78(o78 o78Var, byte b) {
        this.a = b;
        this.b = o78Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        o78 o78Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = (AnimatorSet) o78Var.e;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    o78Var.e = null;
                    break;
                }
                break;
            case 1:
                AnimatorSet animatorSet2 = (AnimatorSet) o78Var.e;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    o78Var.e = null;
                    break;
                }
                break;
            default:
                AnimatorSet animatorSet3 = (AnimatorSet) o78Var.e;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    o78Var.e = null;
                    break;
                }
                break;
        }
    }
}
