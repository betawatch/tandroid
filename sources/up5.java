// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class up5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wp5 b;

    public /* synthetic */ up5(wp5 wp5Var, byte b) {
        this.a = b;
        this.b = wp5Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        wp5 wp5Var = this.b;
        switch (b) {
            case 0:
                if (wp5Var.f0 == animator) {
                    wp5Var.f0 = null;
                    wp5Var.b();
                    break;
                }
                break;
            default:
                if (wp5Var.e0 == animator) {
                    wp5Var.e0 = null;
                    break;
                }
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 1:
                vp5 vp5Var = this.b.d0;
                if (vp5Var != null) {
                    ((br8) vp5Var).a.i0.requestLayout();
                    break;
                }
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }
}
