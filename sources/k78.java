// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class k78 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l78 b;

    public /* synthetic */ k78(l78 l78Var, byte b) {
        this.a = b;
        this.b = l78Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        l78 l78Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = (AnimatorSet) l78Var.e;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    l78Var.e = null;
                    break;
                }
                break;
            case 1:
                AnimatorSet animatorSet2 = (AnimatorSet) l78Var.e;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    l78Var.e = null;
                    break;
                }
                break;
            default:
                AnimatorSet animatorSet3 = (AnimatorSet) l78Var.e;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    l78Var.e = null;
                    break;
                }
                break;
        }
    }
}
