// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class ex5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fx5 b;

    public /* synthetic */ ex5(fx5 fx5Var, byte b) {
        this.a = b;
        this.b = fx5Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        fx5 fx5Var = this.b;
        switch (b) {
            case 0:
                fx5Var.e.T1 = null;
                fx5Var.requestLayout();
                break;
            default:
                fx5Var.e.T1 = null;
                fx5Var.a = false;
                break;
        }
    }
}
