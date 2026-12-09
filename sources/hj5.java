// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class hj5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jj5 b;

    public /* synthetic */ hj5(jj5 jj5Var, byte b) {
        this.a = b;
        this.b = jj5Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        jj5 jj5Var = this.b;
        switch (b) {
            case 0:
                if (jj5Var.c0 == animator) {
                    jj5Var.c0 = null;
                    jj5Var.b();
                    break;
                }
                break;
            default:
                if (jj5Var.b0 == animator) {
                    jj5Var.b0 = null;
                    break;
                }
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 1:
                ij5 ij5Var = this.b.a0;
                if (ij5Var != null) {
                    ((ej8) ij5Var).a.f0.requestLayout();
                    break;
                }
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }
}
