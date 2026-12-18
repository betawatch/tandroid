// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class rf8 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ lg8 c;

    public /* synthetic */ rf8(lg8 lg8Var, boolean z, byte b) {
        this.a = b;
        this.c = lg8Var;
        this.b = z;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        byte b = this.a;
        lg8 lg8Var = this.c;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = lg8Var.Q;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    lg8Var.Q = null;
                    break;
                }
                break;
            default:
                AnimatorSet animatorSet2 = lg8Var.Q;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    lg8Var.Q = null;
                    break;
                }
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        boolean z = this.b;
        lg8 lg8Var = this.c;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = lg8Var.Q;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    if (!z) {
                        lg8Var.R.setVisibility(4);
                        break;
                    } else {
                        lg8Var.P.getContentView().setVisibility(4);
                        break;
                    }
                }
                break;
            default:
                AnimatorSet animatorSet2 = lg8Var.Q;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    if (!z) {
                        lg8Var.T.setVisibility(4);
                        break;
                    } else {
                        lg8Var.S.setVisibility(4);
                        break;
                    }
                }
                break;
        }
    }
}
