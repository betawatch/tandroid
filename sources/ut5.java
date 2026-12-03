// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class ut5 extends AnimatorListenerAdapter {
    public final /* synthetic */ bm8 a;
    public final /* synthetic */ float b;
    public final /* synthetic */ t11 c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ tf9 e;
    public final /* synthetic */ vt5 f;

    public ut5(vt5 vt5Var, bm8 bm8Var, float f, t11 t11Var, boolean z, tf9 tf9Var) {
        this.f = vt5Var;
        this.a = bm8Var;
        this.b = f;
        this.c = t11Var;
        this.d = z;
        this.e = tf9Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        yf9 yf9Var;
        vt5 vt5Var = this.f;
        vt5Var.x = null;
        j68 j68Var = new j68(new bm8[]{this.a});
        zf9 zf9Var = vt5Var.a;
        int currentColor = zf9Var.getCurrentColor();
        float f = this.b * 1.0f;
        j68Var.c = currentColor;
        j68Var.d = f;
        t11 t11Var = this.c;
        j68Var.e = t11Var;
        t11Var.getClass();
        int currentColor2 = t11Var instanceof p11 ? -1 : zf9Var.getCurrentColor();
        m28 painting = zf9Var.getPainting();
        boolean z = this.d;
        painting.c(j68Var, currentColor2, z, null);
        if (z && (yf9Var = zf9Var.a) != null) {
            yf9Var.B();
        }
        tf9 tf9Var = this.e;
        if (tf9Var != null) {
            tf9Var.run();
        }
    }
}
