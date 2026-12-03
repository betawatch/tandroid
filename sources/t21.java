// default package

import android.animation.ObjectAnimator;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class t21 implements w21 {
    public long a;

    public t21(s87 s87Var) {
        this.a = s87.B0(s87Var.k);
        s87Var.e1();
    }

    public final boolean a(vm6 vm6Var) {
        return vm6Var.b == this.a && wm5.c(vm6Var);
    }

    @Override // w21
    public final void c(x21 x21Var, h21 h21Var, ss0 ss0Var, j62 j62Var) {
        x21Var.setInOutOffset(x21Var.getMeasuredHeight());
        j62Var.accept(Float.valueOf(x21Var.getTranslationY()));
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(x21Var, x21.IN_OUT_OFFSET_Y2, 0.0f);
        ofFloat.setDuration(this.a);
        ofFloat.setInterpolator(fv3.d);
        byte b = 5;
        ofFloat.addListener(new v5(h21Var, ss0Var, false, b));
        ofFloat.addUpdateListener(new sk(j62Var, x21Var, b));
        ofFloat.start();
    }

    @Override // w21
    public final void q(x21 x21Var, h21 h21Var, i21 i21Var, sw swVar) {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(x21Var, x21.IN_OUT_OFFSET_Y2, x21Var.getHeight());
        ofFloat.setDuration(175L);
        ofFloat.setInterpolator(fv3.c);
        ofFloat.addListener(new v5(h21Var, i21Var, false, (byte) 6));
        ofFloat.addUpdateListener(new sk(swVar, x21Var, (byte) 4));
        ofFloat.start();
    }
}
