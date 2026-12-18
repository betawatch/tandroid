// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class jy0 extends AnimatorListenerAdapter {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ ox0 c;
    public final /* synthetic */ ty0 d;

    public jy0(ty0 ty0Var, int i, int i2, ox0 ox0Var) {
        this.d = ty0Var;
        this.a = i;
        this.b = i2;
        this.c = ox0Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        int f = lq2.f(1.0f, this.a, this.b);
        ty0 ty0Var = this.d;
        ty0Var.V = f;
        ty0Var.h();
        sy0 sy0Var = ty0Var.f;
        sy0Var.invalidate();
        qy0 qy0Var = ty0Var.b0;
        qy0Var.setBackgroundColor(ty0Var.V);
        ox0 ox0Var = this.c;
        ox0Var.b(qy0Var, 1.0f);
        ty0Var.a = ox0Var.a(j6c.rj);
        sy0Var.invalidate();
    }
}
