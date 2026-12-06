// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class qx0 extends AnimatorListenerAdapter {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ vw0 c;
    public final /* synthetic */ ay0 d;

    public qx0(ay0 ay0Var, int i, int i2, vw0 vw0Var) {
        this.d = ay0Var;
        this.a = i;
        this.b = i2;
        this.c = vw0Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        int f = qo2.f(1.0f, this.a, this.b);
        ay0 ay0Var = this.d;
        ay0Var.S = f;
        ay0Var.i();
        zx0 zx0Var = ay0Var.f;
        zx0Var.invalidate();
        xx0 xx0Var = ay0Var.Y;
        xx0Var.setBackgroundColor(ay0Var.S);
        vw0 vw0Var = this.c;
        vw0Var.b(xx0Var, 1.0f);
        ay0Var.a = vw0Var.a(svb.xj);
        zx0Var.invalidate();
    }
}
