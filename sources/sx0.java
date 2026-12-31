// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class sx0 extends AnimatorListenerAdapter {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ xw0 c;
    public final /* synthetic */ cy0 d;

    public sx0(cy0 cy0Var, int i, int i2, xw0 xw0Var) {
        this.d = cy0Var;
        this.a = i;
        this.b = i2;
        this.c = xw0Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        int f = en2.f(1.0f, this.a, this.b);
        cy0 cy0Var = this.d;
        cy0Var.V = f;
        cy0Var.h();
        by0 by0Var = cy0Var.f;
        by0Var.invalidate();
        zx0 zx0Var = cy0Var.b0;
        zx0Var.setBackgroundColor(cy0Var.V);
        xw0 xw0Var = this.c;
        xw0Var.j(zx0Var, 1.0f);
        cy0Var.a = xw0Var.b(ave.rj);
        by0Var.invalidate();
    }
}
