// default package

import android.animation.ObjectAnimator;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class v21 implements y21 {
    public long a;

    public v21(s67 s67Var) {
        this.a = s67.B0(s67Var.k);
        s67Var.e1();
    }

    @Override // y21
    public final void D(z21 z21Var, j21 j21Var, k21 k21Var, gx gxVar) {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(z21Var, z21.IN_OUT_OFFSET_Y2, z21Var.getHeight());
        ofFloat.setDuration(175L);
        ofFloat.setInterpolator(mu3.c);
        ofFloat.addListener(new v5(j21Var, k21Var, false, (byte) 6));
        ofFloat.addUpdateListener(new ll(gxVar, z21Var, (byte) 4));
        ofFloat.start();
    }

    public final boolean a(wk6 wk6Var) {
        return wk6Var.b == this.a && wk5.c(wk6Var);
    }

    @Override // y21
    public final void p(z21 z21Var, j21 j21Var, vs0 vs0Var, z52 z52Var) {
        z21Var.setInOutOffset(z21Var.getMeasuredHeight());
        z52Var.accept(Float.valueOf(z21Var.getTranslationY()));
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(z21Var, z21.IN_OUT_OFFSET_Y2, 0.0f);
        ofFloat.setDuration(this.a);
        ofFloat.setInterpolator(mu3.d);
        byte b = 5;
        ofFloat.addListener(new v5(j21Var, vs0Var, false, b));
        ofFloat.addUpdateListener(new ll(z52Var, z21Var, b));
        ofFloat.start();
    }
}
