// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class l82 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ m82 b;

    public /* synthetic */ l82(m82 m82Var, byte b) {
        this.a = b;
        this.b = m82Var;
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
        m82 m82Var = this.b;
        switch (b) {
            case 0:
                if (m82Var.R == animator) {
                    m82Var.getSubtitleTextView().setVisibility(4);
                    m82Var.R = null;
                    break;
                }
                break;
            default:
                m82Var.R = null;
                break;
        }
    }
}
