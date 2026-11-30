// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class k82 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l82 b;

    public /* synthetic */ k82(l82 l82Var, byte b) {
        this.a = b;
        this.b = l82Var;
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
        l82 l82Var = this.b;
        switch (b) {
            case 0:
                if (l82Var.R == animator) {
                    l82Var.getSubtitleTextView().setVisibility(4);
                    l82Var.R = null;
                    break;
                }
                break;
            default:
                l82Var.R = null;
                break;
        }
    }
}
