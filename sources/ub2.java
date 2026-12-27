// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class ub2 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vb2 b;

    public /* synthetic */ ub2(vb2 vb2Var, byte b) {
        this.a = b;
        this.b = vb2Var;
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
        vb2 vb2Var = this.b;
        switch (b) {
            case 0:
                if (vb2Var.U == animator) {
                    vb2Var.getSubtitleTextView().setVisibility(4);
                    vb2Var.U = null;
                    break;
                }
                break;
            default:
                vb2Var.U = null;
                break;
        }
    }
}
