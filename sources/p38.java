// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class p38 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ g48 c;

    public /* synthetic */ p38(g48 g48Var, boolean z, byte b) {
        this.a = b;
        this.c = g48Var;
        this.b = z;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        byte b = this.a;
        g48 g48Var = this.c;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = g48Var.N;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    g48Var.N = null;
                    break;
                }
                break;
            default:
                AnimatorSet animatorSet2 = g48Var.N;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    g48Var.N = null;
                    break;
                }
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        boolean z = this.b;
        g48 g48Var = this.c;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = g48Var.N;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    if (!z) {
                        g48Var.O.setVisibility(4);
                        break;
                    } else {
                        g48Var.M.getContentView().setVisibility(4);
                        break;
                    }
                }
                break;
            default:
                AnimatorSet animatorSet2 = g48Var.N;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    if (!z) {
                        g48Var.Q.setVisibility(4);
                        break;
                    } else {
                        g48Var.P.setVisibility(4);
                        break;
                    }
                }
                break;
        }
    }
}
