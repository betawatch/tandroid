// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes3.dex */
public final class lx0 extends AnimatorListenerAdapter {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ qw0 c;
    public final /* synthetic */ vx0 d;

    public lx0(vx0 vx0Var, int i, int i2, qw0 qw0Var) {
        this.d = vx0Var;
        this.a = i;
        this.b = i2;
        this.c = qw0Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        int f = mo2.f(1.0f, this.a, this.b);
        vx0 vx0Var = this.d;
        vx0Var.S = f;
        vx0Var.i();
        ux0 ux0Var = vx0Var.f;
        ux0Var.invalidate();
        sx0 sx0Var = vx0Var.Y;
        sx0Var.setBackgroundColor(vx0Var.S);
        qw0 qw0Var = this.c;
        qw0Var.b(sx0Var, 1.0f);
        vx0Var.a = qw0Var.a(wtb.zj);
        ux0Var.invalidate();
    }
}
