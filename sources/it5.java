// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class it5 extends AnimatorListenerAdapter {
    public final /* synthetic */ fm8 a;
    public final /* synthetic */ float b;
    public final /* synthetic */ c21 c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ we9 e;
    public final /* synthetic */ jt5 f;

    public it5(jt5 jt5Var, fm8 fm8Var, float f, c21 c21Var, boolean z, we9 we9Var) {
        this.f = jt5Var;
        this.a = fm8Var;
        this.b = f;
        this.c = c21Var;
        this.d = z;
        this.e = we9Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        bf9 bf9Var;
        jt5 jt5Var = this.f;
        jt5Var.x = null;
        e78 e78Var = new e78(new fm8[]{this.a});
        cf9 cf9Var = jt5Var.a;
        int currentColor = cf9Var.getCurrentColor();
        float f = this.b * 1.0f;
        e78Var.c = currentColor;
        e78Var.d = f;
        c21 c21Var = this.c;
        e78Var.e = c21Var;
        c21Var.getClass();
        int currentColor2 = c21Var instanceof y11 ? -1 : cf9Var.getCurrentColor();
        q38 painting = cf9Var.getPainting();
        boolean z = this.d;
        painting.c(e78Var, currentColor2, z, null);
        if (z && (bf9Var = cf9Var.a) != null) {
            bf9Var.B1();
        }
        we9 we9Var = this.e;
        if (we9Var != null) {
            we9Var.run();
        }
    }
}
