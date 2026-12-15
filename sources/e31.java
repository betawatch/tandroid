// default package

import android.animation.ObjectAnimator;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class e31 implements h31 {
    public long a;

    public e31(ab7 ab7Var) {
        this.a = ab7.B0(ab7Var.k);
        ab7Var.f1();
    }

    public final boolean a(pp6 pp6Var) {
        return pp6Var.b == this.a && lp5.c(pp6Var);
    }

    @Override // h31
    public final void l(i31 i31Var, s21 s21Var, ct0 ct0Var, p62 p62Var) {
        i31Var.setInOutOffset(i31Var.getMeasuredHeight());
        p62Var.accept(Float.valueOf(i31Var.getTranslationY()));
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(i31Var, i31.IN_OUT_OFFSET_Y2, 0.0f);
        ofFloat.setDuration(this.a);
        ofFloat.setInterpolator(dw3.d);
        ofFloat.addListener(new v5((Runnable) s21Var, (Runnable) ct0Var, (byte) 6));
        ofFloat.addUpdateListener(new fl(p62Var, i31Var, (byte) 5));
        ofFloat.start();
    }

    @Override // h31
    public final void o(i31 i31Var, s21 s21Var, t21 t21Var, dx dxVar) {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(i31Var, i31.IN_OUT_OFFSET_Y2, i31Var.getHeight());
        ofFloat.setDuration(175L);
        ofFloat.setInterpolator(dw3.c);
        ofFloat.addListener(new v5((Runnable) s21Var, (Runnable) t21Var, (byte) 7));
        ofFloat.addUpdateListener(new fl(dxVar, i31Var, (byte) 4));
        ofFloat.start();
    }
}
