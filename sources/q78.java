// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class q78 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ r78 b;

    public /* synthetic */ q78(r78 r78Var, byte b) {
        this.a = b;
        this.b = r78Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        r78 r78Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = (AnimatorSet) r78Var.e;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    r78Var.e = null;
                    break;
                }
                break;
            case 1:
                AnimatorSet animatorSet2 = (AnimatorSet) r78Var.e;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    r78Var.e = null;
                    break;
                }
                break;
            default:
                AnimatorSet animatorSet3 = (AnimatorSet) r78Var.e;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    r78Var.e = null;
                    break;
                }
                break;
        }
    }
}
