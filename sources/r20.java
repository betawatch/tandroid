// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class r20 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ f30 b;

    public /* synthetic */ r20(f30 f30Var, byte b) {
        this.a = b;
        this.b = f30Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 2:
                this.b.r2 = null;
                break;
            default:
                super.onAnimationCancel(animator);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        f30 f30Var = this.b;
        switch (b) {
            case 0:
                f30Var.b2 = false;
                break;
            case 1:
                f30Var.X1.setVisibility(4);
                f30Var.Y1.setImageBitmap(null);
                f30Var.b2 = false;
                break;
        }
    }

    private final void a(Animator animator) {
    }
}
