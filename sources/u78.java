// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class u78 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ m88 c;

    public /* synthetic */ u78(m88 m88Var, boolean z, byte b) {
        this.a = b;
        this.c = m88Var;
        this.b = z;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        byte b = this.a;
        m88 m88Var = this.c;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = m88Var.N;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    m88Var.N = null;
                    break;
                }
                break;
            default:
                AnimatorSet animatorSet2 = m88Var.N;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    m88Var.N = null;
                    break;
                }
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        boolean z = this.b;
        m88 m88Var = this.c;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = m88Var.N;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    if (!z) {
                        m88Var.O.setVisibility(4);
                        break;
                    } else {
                        m88Var.M.getContentView().setVisibility(4);
                        break;
                    }
                }
                break;
            default:
                AnimatorSet animatorSet2 = m88Var.N;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    if (!z) {
                        m88Var.Q.setVisibility(4);
                        break;
                    } else {
                        m88Var.P.setVisibility(4);
                        break;
                    }
                }
                break;
        }
    }
}
