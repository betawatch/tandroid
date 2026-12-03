// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class i58 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ a68 c;

    public /* synthetic */ i58(a68 a68Var, boolean z, byte b) {
        this.a = b;
        this.c = a68Var;
        this.b = z;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        byte b = this.a;
        a68 a68Var = this.c;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = a68Var.N;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    a68Var.N = null;
                    break;
                }
                break;
            default:
                AnimatorSet animatorSet2 = a68Var.N;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    a68Var.N = null;
                    break;
                }
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        boolean z = this.b;
        a68 a68Var = this.c;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = a68Var.N;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    if (!z) {
                        a68Var.O.setVisibility(4);
                        break;
                    } else {
                        a68Var.M.getContentView().setVisibility(4);
                        break;
                    }
                }
                break;
            default:
                AnimatorSet animatorSet2 = a68Var.N;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    if (!z) {
                        a68Var.Q.setVisibility(4);
                        break;
                    } else {
                        a68Var.P.setVisibility(4);
                        break;
                    }
                }
                break;
        }
    }
}
