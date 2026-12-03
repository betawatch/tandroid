// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class bc5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dd5 b;

    public /* synthetic */ bc5(dd5 dd5Var, byte b) {
        this.a = b;
        this.b = dd5Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        dd5 dd5Var = this.b;
        switch (b) {
            case 0:
                dd5Var.K1.setVisibility(4);
                dd5Var.L1.setVisibility(4);
                dd5Var.J1.setVisibility(4);
                break;
            default:
                dd5Var.W1 = null;
                break;
        }
    }
}
