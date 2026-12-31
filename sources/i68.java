// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class i68 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ x68 c;

    public /* synthetic */ i68(x68 x68Var, boolean z, byte b) {
        this.a = b;
        this.c = x68Var;
        this.b = z;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        byte b = this.a;
        x68 x68Var = this.c;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = x68Var.Q;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    x68Var.Q = null;
                    break;
                }
                break;
            default:
                AnimatorSet animatorSet2 = x68Var.Q;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    x68Var.Q = null;
                    break;
                }
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        boolean z = this.b;
        x68 x68Var = this.c;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = x68Var.Q;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    if (!z) {
                        x68Var.R.setVisibility(4);
                        break;
                    } else {
                        x68Var.P.getContentView().setVisibility(4);
                        break;
                    }
                }
                break;
            default:
                AnimatorSet animatorSet2 = x68Var.Q;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    if (!z) {
                        x68Var.T.setVisibility(4);
                        break;
                    } else {
                        x68Var.S.setVisibility(4);
                        break;
                    }
                }
                break;
        }
    }
}
