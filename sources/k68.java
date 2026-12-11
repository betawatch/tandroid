// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class k68 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l68 b;

    public /* synthetic */ k68(l68 l68Var, byte b) {
        this.a = b;
        this.b = l68Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        l68 l68Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = (AnimatorSet) l68Var.e;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    l68Var.e = null;
                    break;
                }
                break;
            case 1:
                AnimatorSet animatorSet2 = (AnimatorSet) l68Var.e;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    l68Var.e = null;
                    break;
                }
                break;
            default:
                AnimatorSet animatorSet3 = (AnimatorSet) l68Var.e;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    l68Var.e = null;
                    break;
                }
                break;
        }
    }
}
