// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class ue8 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ve8 b;

    public /* synthetic */ ue8(ve8 ve8Var, byte b) {
        this.a = b;
        this.b = ve8Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ve8 ve8Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = (AnimatorSet) ve8Var.e;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    ve8Var.e = null;
                    break;
                }
                break;
            case 1:
                AnimatorSet animatorSet2 = (AnimatorSet) ve8Var.e;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    ve8Var.e = null;
                    break;
                }
                break;
            default:
                AnimatorSet animatorSet3 = (AnimatorSet) ve8Var.e;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    ve8Var.e = null;
                    break;
                }
                break;
        }
    }
}
