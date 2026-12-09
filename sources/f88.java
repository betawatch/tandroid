// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class f88 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ w88 c;

    public /* synthetic */ f88(w88 w88Var, boolean z, byte b) {
        this.a = b;
        this.c = w88Var;
        this.b = z;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        byte b = this.a;
        w88 w88Var = this.c;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = w88Var.N;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    w88Var.N = null;
                    break;
                }
                break;
            default:
                AnimatorSet animatorSet2 = w88Var.N;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    w88Var.N = null;
                    break;
                }
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        boolean z = this.b;
        w88 w88Var = this.c;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = w88Var.N;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    if (!z) {
                        w88Var.O.setVisibility(4);
                        break;
                    } else {
                        w88Var.M.getContentView().setVisibility(4);
                        break;
                    }
                }
                break;
            default:
                AnimatorSet animatorSet2 = w88Var.N;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    if (!z) {
                        w88Var.Q.setVisibility(4);
                        break;
                    } else {
                        w88Var.P.setVisibility(4);
                        break;
                    }
                }
                break;
        }
    }
}
