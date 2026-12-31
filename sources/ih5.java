// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class ih5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kh5 b;

    public /* synthetic */ ih5(kh5 kh5Var, byte b) {
        this.a = b;
        this.b = kh5Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        kh5 kh5Var = this.b;
        switch (b) {
            case 0:
                if (kh5Var.f0 == animator) {
                    kh5Var.f0 = null;
                    kh5Var.b();
                    break;
                }
                break;
            default:
                if (kh5Var.e0 == animator) {
                    kh5Var.e0 = null;
                    break;
                }
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 1:
                jh5 jh5Var = this.b.d0;
                if (jh5Var != null) {
                    ((pg8) jh5Var).a.i0.requestLayout();
                    break;
                }
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }
}
