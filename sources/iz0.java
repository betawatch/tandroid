// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class iz0 extends AnimatorListenerAdapter {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ ny0 c;
    public final /* synthetic */ sz0 d;

    public iz0(sz0 sz0Var, int i, int i2, ny0 ny0Var) {
        this.d = sz0Var;
        this.a = i;
        this.b = i2;
        this.c = ny0Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        int f = or2.f(1.0f, this.a, this.b);
        sz0 sz0Var = this.d;
        sz0Var.V = f;
        sz0Var.h();
        rz0 rz0Var = sz0Var.f;
        rz0Var.invalidate();
        pz0 pz0Var = sz0Var.b0;
        pz0Var.setBackgroundColor(sz0Var.V);
        ny0 ny0Var = this.c;
        ny0Var.b(pz0Var, 1.0f);
        sz0Var.a = ny0Var.a(l8c.rj);
        rz0Var.invalidate();
    }
}
