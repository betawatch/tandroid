// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class t48 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ l58 c;

    public /* synthetic */ t48(l58 l58Var, boolean z, byte b) {
        this.a = b;
        this.c = l58Var;
        this.b = z;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        byte b = this.a;
        l58 l58Var = this.c;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = l58Var.N;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    l58Var.N = null;
                    break;
                }
                break;
            default:
                AnimatorSet animatorSet2 = l58Var.N;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    l58Var.N = null;
                    break;
                }
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        boolean z = this.b;
        l58 l58Var = this.c;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = l58Var.N;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    if (!z) {
                        l58Var.O.setVisibility(4);
                        break;
                    } else {
                        l58Var.M.getContentView().setVisibility(4);
                        break;
                    }
                }
                break;
            default:
                AnimatorSet animatorSet2 = l58Var.N;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    if (!z) {
                        l58Var.Q.setVisibility(4);
                        break;
                    } else {
                        l58Var.P.setVisibility(4);
                        break;
                    }
                }
                break;
        }
    }
}
