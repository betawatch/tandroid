// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class o78 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p78 b;

    public /* synthetic */ o78(p78 p78Var, byte b) {
        this.a = b;
        this.b = p78Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        p78 p78Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = (AnimatorSet) p78Var.e;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    p78Var.e = null;
                    break;
                }
                break;
            case 1:
                AnimatorSet animatorSet2 = (AnimatorSet) p78Var.e;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    p78Var.e = null;
                    break;
                }
                break;
            default:
                AnimatorSet animatorSet3 = (AnimatorSet) p78Var.e;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    p78Var.e = null;
                    break;
                }
                break;
        }
    }
}
