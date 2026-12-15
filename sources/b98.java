// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class b98 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ u98 c;

    public /* synthetic */ b98(u98 u98Var, boolean z, byte b) {
        this.a = b;
        this.c = u98Var;
        this.b = z;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        byte b = this.a;
        u98 u98Var = this.c;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = u98Var.N;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    u98Var.N = null;
                    break;
                }
                break;
            default:
                AnimatorSet animatorSet2 = u98Var.N;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    u98Var.N = null;
                    break;
                }
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        boolean z = this.b;
        u98 u98Var = this.c;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = u98Var.N;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    if (!z) {
                        u98Var.O.setVisibility(4);
                        break;
                    } else {
                        u98Var.M.getContentView().setVisibility(4);
                        break;
                    }
                }
                break;
            default:
                AnimatorSet animatorSet2 = u98Var.N;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    if (!z) {
                        u98Var.Q.setVisibility(4);
                        break;
                    } else {
                        u98Var.P.setVisibility(4);
                        break;
                    }
                }
                break;
        }
    }
}
