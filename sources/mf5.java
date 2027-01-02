// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class mf5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ of5 b;

    public /* synthetic */ mf5(of5 of5Var, byte b) {
        this.a = b;
        this.b = of5Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        of5 of5Var = this.b;
        switch (b) {
            case 0:
                if (of5Var.f0 == animator) {
                    of5Var.f0 = null;
                    of5Var.b();
                    break;
                }
                break;
            default:
                if (of5Var.e0 == animator) {
                    of5Var.e0 = null;
                    break;
                }
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 1:
                nf5 nf5Var = this.b.d0;
                if (nf5Var != null) {
                    ((wd8) nf5Var).a.i0.requestLayout();
                    break;
                }
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }
}
