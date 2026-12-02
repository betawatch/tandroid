// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class tg5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vg5 b;

    public /* synthetic */ tg5(vg5 vg5Var, byte b) {
        this.a = b;
        this.b = vg5Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        vg5 vg5Var = this.b;
        switch (b) {
            case 0:
                if (vg5Var.c0 == animator) {
                    vg5Var.c0 = null;
                    vg5Var.b();
                    break;
                }
                break;
            default:
                if (vg5Var.b0 == animator) {
                    vg5Var.b0 = null;
                    break;
                }
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 1:
                ug5 ug5Var = this.b.a0;
                if (ug5Var != null) {
                    ((vf8) ug5Var).a.f0.requestLayout();
                    break;
                }
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }
}
