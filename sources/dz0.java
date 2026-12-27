// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class dz0 extends AnimatorListenerAdapter {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ iy0 c;
    public final /* synthetic */ nz0 d;

    public dz0(nz0 nz0Var, int i, int i2, iy0 iy0Var) {
        this.d = nz0Var;
        this.a = i;
        this.b = i2;
        this.c = iy0Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        int f = gr2.f(1.0f, this.a, this.b);
        nz0 nz0Var = this.d;
        nz0Var.V = f;
        nz0Var.h();
        mz0 mz0Var = nz0Var.f;
        mz0Var.invalidate();
        kz0 kz0Var = nz0Var.b0;
        kz0Var.setBackgroundColor(nz0Var.V);
        iy0 iy0Var = this.c;
        iy0Var.b(kz0Var, 1.0f);
        nz0Var.a = iy0Var.a(ord.rj);
        mz0Var.invalidate();
    }
}
