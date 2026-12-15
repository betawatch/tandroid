// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class kw5 extends AnimatorListenerAdapter {
    public final /* synthetic */ qp8 a;
    public final /* synthetic */ float b;
    public final /* synthetic */ e21 c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ jj9 e;
    public final /* synthetic */ lw5 f;

    public kw5(lw5 lw5Var, qp8 qp8Var, float f, e21 e21Var, boolean z, jj9 jj9Var) {
        this.f = lw5Var;
        this.a = qp8Var;
        this.b = f;
        this.c = e21Var;
        this.d = z;
        this.e = jj9Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        oj9 oj9Var;
        lw5 lw5Var = this.f;
        lw5Var.x = null;
        aa8 aa8Var = new aa8(new qp8[]{this.a});
        pj9 pj9Var = lw5Var.a;
        int currentColor = pj9Var.getCurrentColor();
        float f = this.b * 1.0f;
        aa8Var.c = currentColor;
        aa8Var.d = f;
        e21 e21Var = this.c;
        aa8Var.e = e21Var;
        e21Var.getClass();
        int currentColor2 = e21Var instanceof a21 ? -1 : pj9Var.getCurrentColor();
        c68 painting = pj9Var.getPainting();
        boolean z = this.d;
        painting.c(aa8Var, currentColor2, z, null);
        if (z && (oj9Var = pj9Var.a) != null) {
            oj9Var.Y();
        }
        jj9 jj9Var = this.e;
        if (jj9Var != null) {
            jj9Var.run();
        }
    }
}
