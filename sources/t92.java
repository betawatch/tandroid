// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class t92 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ u92 b;

    public /* synthetic */ t92(u92 u92Var, byte b) {
        this.a = b;
        this.b = u92Var;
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
        u92 u92Var = this.b;
        switch (b) {
            case 0:
                if (u92Var.R == animator) {
                    u92Var.getSubtitleTextView().setVisibility(4);
                    u92Var.R = null;
                    break;
                }
                break;
            default:
                u92Var.R = null;
                break;
        }
    }
}
