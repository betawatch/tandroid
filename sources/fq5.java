// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class fq5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hq5 b;

    public /* synthetic */ fq5(hq5 hq5Var, byte b) {
        this.a = b;
        this.b = hq5Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        hq5 hq5Var = this.b;
        switch (b) {
            case 0:
                if (hq5Var.f0 == animator) {
                    hq5Var.f0 = null;
                    hq5Var.b();
                    break;
                }
                break;
            default:
                if (hq5Var.e0 == animator) {
                    hq5Var.e0 = null;
                    break;
                }
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 1:
                gq5 gq5Var = this.b.d0;
                if (gq5Var != null) {
                    ((gs8) gq5Var).a.i0.requestLayout();
                    break;
                }
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }
}
