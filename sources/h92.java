// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class h92 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ i92 b;

    public /* synthetic */ h92(i92 i92Var, byte b) {
        this.a = b;
        this.b = i92Var;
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
        i92 i92Var = this.b;
        switch (b) {
            case 0:
                if (i92Var.R == animator) {
                    i92Var.getSubtitleTextView().setVisibility(4);
                    i92Var.R = null;
                    break;
                }
                break;
            default:
                i92Var.R = null;
                break;
        }
    }
}
