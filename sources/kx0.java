// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final class kx0 extends AnimatorListenerAdapter {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ pw0 c;
    public final /* synthetic */ ux0 d;

    public kx0(ux0 ux0Var, int i, int i2, pw0 pw0Var) {
        this.d = ux0Var;
        this.a = i;
        this.b = i2;
        this.c = pw0Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        int f = lo2.f(1.0f, this.a, this.b);
        ux0 ux0Var = this.d;
        ux0Var.S = f;
        ux0Var.i();
        tx0 tx0Var = ux0Var.f;
        tx0Var.invalidate();
        rx0 rx0Var = ux0Var.Y;
        rx0Var.setBackgroundColor(ux0Var.S);
        pw0 pw0Var = this.c;
        pw0Var.b(rx0Var, 1.0f);
        ux0Var.a = pw0Var.a(wtb.zj);
        tx0Var.invalidate();
    }
}
