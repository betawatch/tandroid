// default package

import android.animation.ObjectAnimator;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class p31 implements s31 {
    public long a;

    public p31(dc7 dc7Var) {
        this.a = dc7.E0(dc7Var.k);
        dc7Var.j1();
    }

    @Override // s31
    public final void I(t31 t31Var, d31 d31Var, e31 e31Var, px pxVar) {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(t31Var, t31.IN_OUT_OFFSET_Y2, t31Var.getHeight());
        ofFloat.setDuration(175L);
        ofFloat.setInterpolator(tw3.c);
        ofFloat.addListener(new u5((Runnable) d31Var, (Runnable) e31Var, (byte) 7));
        ofFloat.addUpdateListener(new rl(pxVar, t31Var, (byte) 4));
        ofFloat.start();
    }

    public final boolean a(pq6 pq6Var) {
        return pq6Var.b == this.a && rp5.c(pq6Var);
    }

    @Override // s31
    public final void d(t31 t31Var, d31 d31Var, nt0 nt0Var, i62 i62Var) {
        t31Var.setInOutOffset(t31Var.getMeasuredHeight());
        i62Var.accept(Float.valueOf(t31Var.getTranslationY()));
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(t31Var, t31.IN_OUT_OFFSET_Y2, 0.0f);
        ofFloat.setDuration(this.a);
        ofFloat.setInterpolator(tw3.d);
        ofFloat.addListener(new u5((Runnable) d31Var, (Runnable) nt0Var, (byte) 6));
        ofFloat.addUpdateListener(new rl(i62Var, t31Var, (byte) 5));
        ofFloat.start();
    }
}
