// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final class da8 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nb8 b;

    public /* synthetic */ da8(nb8 nb8Var, byte b) {
        this.a = b;
        this.b = nb8Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        ha8 ha8Var;
        Runnable runnable;
        byte b = this.a;
        nb8 nb8Var = this.b;
        switch (b) {
            case 0:
                nb8Var.n3 = 0.0f;
                nb8Var.l3.setAlpha(1.0f);
                nb8Var.l3.setVisibility(8);
                nb8Var.l3.k();
                break;
            default:
                super.onAnimationEnd(animator);
                nb8Var.H2.e();
                nb8Var.B2 = nb8Var.i2;
                fa8 fa8Var = nb8Var.V1;
                if (fa8Var != null && (runnable = fa8Var.x) != null) {
                    runnable.run();
                    fa8Var.x = null;
                }
                if (nb8Var.E1 && !nb8Var.p2) {
                    gib gibVar = ((xhb) nb8Var.K1).d;
                    if (gibVar.y) {
                        gibVar.y = false;
                        gibVar.U();
                    }
                }
                if (!nb8Var.p2 && (ha8Var = nb8Var.X2) != null) {
                    ha8Var.setVisibility(8);
                }
                nb8Var.P2 = true;
                nb8Var.invalidate();
                break;
        }
    }
}
