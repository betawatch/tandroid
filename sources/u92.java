// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class u92 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ v92 b;

    public /* synthetic */ u92(v92 v92Var, byte b) {
        this.a = b;
        this.b = v92Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 0:
                this.b.U = null;
                break;
            default:
                super.onAnimationCancel(animator);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        v92 v92Var = this.b;
        switch (b) {
            case 0:
                if (v92Var.U == animator) {
                    v92Var.getSubtitleTextView().setVisibility(4);
                    v92Var.U = null;
                    break;
                }
                break;
            default:
                v92Var.U = null;
                break;
        }
    }
}
