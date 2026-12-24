// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class ra8 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ jb8 c;

    public /* synthetic */ ra8(jb8 jb8Var, boolean z, byte b) {
        this.a = b;
        this.c = jb8Var;
        this.b = z;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        byte b = this.a;
        jb8 jb8Var = this.c;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = jb8Var.N;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    jb8Var.N = null;
                    break;
                }
                break;
            default:
                AnimatorSet animatorSet2 = jb8Var.N;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    jb8Var.N = null;
                    break;
                }
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        boolean z = this.b;
        jb8 jb8Var = this.c;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = jb8Var.N;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    if (!z) {
                        jb8Var.O.setVisibility(4);
                        break;
                    } else {
                        jb8Var.M.getContentView().setVisibility(4);
                        break;
                    }
                }
                break;
            default:
                AnimatorSet animatorSet2 = jb8Var.N;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    if (!z) {
                        jb8Var.Q.setVisibility(4);
                        break;
                    } else {
                        jb8Var.P.setVisibility(4);
                        break;
                    }
                }
                break;
        }
    }
}
