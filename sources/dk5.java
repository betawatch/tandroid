// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class dk5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fk5 b;

    public /* synthetic */ dk5(fk5 fk5Var, byte b) {
        this.a = b;
        this.b = fk5Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        fk5 fk5Var = this.b;
        switch (b) {
            case 0:
                if (fk5Var.c0 == animator) {
                    fk5Var.c0 = null;
                    fk5Var.b();
                    break;
                }
                break;
            default:
                if (fk5Var.b0 == animator) {
                    fk5Var.b0 = null;
                    break;
                }
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 1:
                ek5 ek5Var = this.b.a0;
                if (ek5Var != null) {
                    ((zj8) ek5Var).a.f0.requestLayout();
                    break;
                }
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }
}
