// default package

import android.animation.ObjectAnimator;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class h21 implements k21 {
    public long a;

    public h21(z77 z77Var) {
        this.a = z77.B0(z77Var.k);
        z77Var.e1();
    }

    public final boolean a(cm6 cm6Var) {
        return cm6Var.b == this.a && cm5.c(cm6Var);
    }

    @Override // k21
    public final void c(l21 l21Var, v11 v11Var, gs0 gs0Var, w52 w52Var) {
        l21Var.setInOutOffset(l21Var.getMeasuredHeight());
        w52Var.accept(Float.valueOf(l21Var.getTranslationY()));
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(l21Var, l21.IN_OUT_OFFSET_Y2, 0.0f);
        ofFloat.setDuration(this.a);
        ofFloat.setInterpolator(lu3.d);
        byte b = 5;
        ofFloat.addListener(new v5(v11Var, gs0Var, false, b));
        ofFloat.addUpdateListener(new kk(w52Var, l21Var, b));
        ofFloat.start();
    }

    @Override // k21
    public final void v(l21 l21Var, v11 v11Var, w11 w11Var, fw fwVar) {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(l21Var, l21.IN_OUT_OFFSET_Y2, l21Var.getHeight());
        ofFloat.setDuration(175L);
        ofFloat.setInterpolator(lu3.c);
        ofFloat.addListener(new v5(v11Var, w11Var, false, (byte) 6));
        ofFloat.addUpdateListener(new kk(fwVar, l21Var, (byte) 4));
        ofFloat.start();
    }
}
