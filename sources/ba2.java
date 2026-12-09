// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class ba2 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ca2 b;

    public /* synthetic */ ba2(ca2 ca2Var, byte b) {
        this.a = b;
        this.b = ca2Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 0:
                this.b.R = null;
                break;
            default:
                super.onAnimationCancel(animator);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ca2 ca2Var = this.b;
        switch (b) {
            case 0:
                if (ca2Var.R == animator) {
                    ca2Var.getSubtitleTextView().setVisibility(4);
                    ca2Var.R = null;
                    break;
                }
                break;
            default:
                ca2Var.R = null;
                break;
        }
    }
}
