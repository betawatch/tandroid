// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class s92 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ t92 b;

    public /* synthetic */ s92(t92 t92Var, byte b) {
        this.a = b;
        this.b = t92Var;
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
        t92 t92Var = this.b;
        switch (b) {
            case 0:
                if (t92Var.R == animator) {
                    t92Var.getSubtitleTextView().setVisibility(4);
                    t92Var.R = null;
                    break;
                }
                break;
            default:
                t92Var.R = null;
                break;
        }
    }
}
