// default package

import android.animation.ObjectAnimator;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class p41 implements s41 {
    public long a;

    public p41(hh7 hh7Var) {
        this.a = hh7.E0(hh7Var.k);
        hh7Var.i1();
    }

    public final boolean a(aw6 aw6Var) {
        return aw6Var.b == this.a && cv5.c(aw6Var);
    }

    @Override // s41
    public final void d(t41 t41Var, d41 d41Var, lu0 lu0Var, g82 g82Var) {
        t41Var.setInOutOffset(t41Var.getMeasuredHeight());
        g82Var.accept(Float.valueOf(t41Var.getTranslationY()));
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(t41Var, t41.IN_OUT_OFFSET_Y2, 0.0f);
        ofFloat.setDuration(this.a);
        ofFloat.setInterpolator(sz3.d);
        ofFloat.addListener(new v5((Runnable) d41Var, (Runnable) lu0Var, (byte) 6));
        ofFloat.addUpdateListener(new em(g82Var, t41Var, (byte) 5));
        ofFloat.start();
    }

    @Override // s41
    public final void m(t41 t41Var, d41 d41Var, e41 e41Var, ey eyVar) {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(t41Var, t41.IN_OUT_OFFSET_Y2, t41Var.getHeight());
        ofFloat.setDuration(175L);
        ofFloat.setInterpolator(sz3.c);
        ofFloat.addListener(new v5((Runnable) d41Var, (Runnable) e41Var, (byte) 7));
        ofFloat.addUpdateListener(new em(eyVar, t41Var, (byte) 4));
        ofFloat.start();
    }
}
