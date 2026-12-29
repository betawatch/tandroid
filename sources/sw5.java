// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class sw5 extends AnimatorListenerAdapter {
    public final /* synthetic */ zq8 a;
    public final /* synthetic */ float b;
    public final /* synthetic */ o21 c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ gk9 e;
    public final /* synthetic */ tw5 f;

    public sw5(tw5 tw5Var, zq8 zq8Var, float f, o21 o21Var, boolean z, gk9 gk9Var) {
        this.f = tw5Var;
        this.a = zq8Var;
        this.b = f;
        this.c = o21Var;
        this.d = z;
        this.e = gk9Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        lk9 lk9Var;
        tw5 tw5Var = this.f;
        tw5Var.x = null;
        ub8 ub8Var = new ub8(new zq8[]{this.a});
        mk9 mk9Var = tw5Var.a;
        int currentColor = mk9Var.getCurrentColor();
        float f = this.b * 1.0f;
        ub8Var.c = currentColor;
        ub8Var.d = f;
        o21 o21Var = this.c;
        ub8Var.e = o21Var;
        o21Var.getClass();
        int currentColor2 = o21Var instanceof k21 ? -1 : mk9Var.getCurrentColor();
        a88 painting = mk9Var.getPainting();
        boolean z = this.d;
        painting.c(ub8Var, currentColor2, z, null);
        if (z && (lk9Var = mk9Var.a) != null) {
            lk9Var.q0();
        }
        gk9 gk9Var = this.e;
        if (gk9Var != null) {
            gk9Var.run();
        }
    }
}
