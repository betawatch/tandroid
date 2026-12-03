// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class df5 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gf5 b;

    public /* synthetic */ df5(gf5 gf5Var, byte b) {
        this.a = b;
        this.b = gf5Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        gf5 gf5Var = this.b;
        switch (b) {
            case 0:
                gf5Var.J0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gf5Var.invalidate();
                break;
            default:
                gf5Var.getClass();
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gf5Var.c = floatValue;
                dd5 dd5Var = gf5Var.k0;
                dd5Var.q3.setAlpha(1.0f - floatValue);
                wb5 wb5Var = dd5Var.D1;
                wb5Var.setAlpha((1.0f - dd5Var.P3.c) * (wb5Var.getTag() != null ? 1.0f : 0.0f));
                dd5Var.t1(dd5Var.o2);
                gf5Var.j();
                break;
        }
    }
}
