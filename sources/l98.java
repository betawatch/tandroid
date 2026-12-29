// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class l98 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ m98 b;

    public /* synthetic */ l98(m98 m98Var, byte b) {
        this.a = b;
        this.b = m98Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        m98 m98Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = (AnimatorSet) m98Var.e;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    m98Var.e = null;
                    break;
                }
                break;
            case 1:
                AnimatorSet animatorSet2 = (AnimatorSet) m98Var.e;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    m98Var.e = null;
                    break;
                }
                break;
            default:
                AnimatorSet animatorSet3 = (AnimatorSet) m98Var.e;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    m98Var.e = null;
                    break;
                }
                break;
        }
    }
}
