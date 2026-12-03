// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class oh5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qh5 b;

    public /* synthetic */ oh5(qh5 qh5Var, byte b) {
        this.a = b;
        this.b = qh5Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        qh5 qh5Var = this.b;
        switch (b) {
            case 0:
                if (qh5Var.c0 == animator) {
                    qh5Var.c0 = null;
                    qh5Var.b();
                    break;
                }
                break;
            default:
                if (qh5Var.b0 == animator) {
                    qh5Var.b0 = null;
                    break;
                }
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 1:
                ph5 ph5Var = this.b.a0;
                if (ph5Var != null) {
                    ((lg8) ph5Var).a.f0.requestLayout();
                    break;
                }
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }
}
