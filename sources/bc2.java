// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class bc2 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cc2 b;

    public /* synthetic */ bc2(cc2 cc2Var, byte b) {
        this.a = b;
        this.b = cc2Var;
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
        cc2 cc2Var = this.b;
        switch (b) {
            case 0:
                if (cc2Var.U == animator) {
                    cc2Var.getSubtitleTextView().setVisibility(4);
                    cc2Var.U = null;
                    break;
                }
                break;
            default:
                cc2Var.U = null;
                break;
        }
    }
}
