// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class j58 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ b68 c;

    public /* synthetic */ j58(b68 b68Var, boolean z, byte b) {
        this.a = b;
        this.c = b68Var;
        this.b = z;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        byte b = this.a;
        b68 b68Var = this.c;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = b68Var.N;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    b68Var.N = null;
                    break;
                }
                break;
            default:
                AnimatorSet animatorSet2 = b68Var.N;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    b68Var.N = null;
                    break;
                }
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        boolean z = this.b;
        b68 b68Var = this.c;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = b68Var.N;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    if (!z) {
                        b68Var.O.setVisibility(4);
                        break;
                    } else {
                        b68Var.M.getContentView().setVisibility(4);
                        break;
                    }
                }
                break;
            default:
                AnimatorSet animatorSet2 = b68Var.N;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    if (!z) {
                        b68Var.Q.setVisibility(4);
                        break;
                    } else {
                        b68Var.P.setVisibility(4);
                        break;
                    }
                }
                break;
        }
    }
}
