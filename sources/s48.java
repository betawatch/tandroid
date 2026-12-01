// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class s48 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ j58 c;

    public /* synthetic */ s48(j58 j58Var, boolean z, byte b) {
        this.a = b;
        this.c = j58Var;
        this.b = z;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        byte b = this.a;
        j58 j58Var = this.c;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = j58Var.N;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    j58Var.N = null;
                    break;
                }
                break;
            default:
                AnimatorSet animatorSet2 = j58Var.N;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    j58Var.N = null;
                    break;
                }
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        boolean z = this.b;
        j58 j58Var = this.c;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = j58Var.N;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    if (!z) {
                        j58Var.O.setVisibility(4);
                        break;
                    } else {
                        j58Var.M.getContentView().setVisibility(4);
                        break;
                    }
                }
                break;
            default:
                AnimatorSet animatorSet2 = j58Var.N;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    if (!z) {
                        j58Var.Q.setVisibility(4);
                        break;
                    } else {
                        j58Var.P.setVisibility(4);
                        break;
                    }
                }
                break;
        }
    }
}
