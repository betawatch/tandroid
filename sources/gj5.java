// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class gj5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ij5 b;

    public /* synthetic */ gj5(ij5 ij5Var, byte b) {
        this.a = b;
        this.b = ij5Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ij5 ij5Var = this.b;
        switch (b) {
            case 0:
                if (ij5Var.c0 == animator) {
                    ij5Var.c0 = null;
                    ij5Var.b();
                    break;
                }
                break;
            default:
                if (ij5Var.b0 == animator) {
                    ij5Var.b0 = null;
                    break;
                }
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 1:
                hj5 hj5Var = this.b.a0;
                if (hj5Var != null) {
                    ((vi8) hj5Var).a.f0.requestLayout();
                    break;
                }
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }
}
