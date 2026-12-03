// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gy0 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ iy0 b;

    public /* synthetic */ gy0(iy0 iy0Var, byte b) {
        this.a = b;
        this.b = iy0Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        iy0 iy0Var = this.b;
        switch (b) {
            case 0:
                ky0 ky0Var = iy0Var.H;
                ky0Var.b.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                ky0Var.b0();
                ky0Var.j0(ky0Var.b.getTranslationY());
                iy0Var.invalidate();
                break;
            case 1:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                iy0Var.E = floatValue;
                ky0 ky0Var2 = iy0Var.H;
                ky0Var2.b.setTranslationX(floatValue);
                ky0Var2.c.invalidate();
                break;
            case 2:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                iy0Var.E = floatValue2;
                ky0 ky0Var3 = iy0Var.H;
                ky0Var3.b.setTranslationX(floatValue2);
                ky0Var3.c.invalidate();
                break;
            case 3:
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ky0 ky0Var4 = iy0Var.H;
                ky0Var4.Y.setAlpha(ky0Var4.n0 ? (int) (ky0Var4.o0 * floatValue3) : 0);
                break;
            default:
                ky0 ky0Var5 = iy0Var.H;
                by0 by0Var = ky0Var5.c;
                if (by0Var != null) {
                    by0Var.invalidate();
                }
                ky0Var5.b0();
                break;
        }
    }
}
