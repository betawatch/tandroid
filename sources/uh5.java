// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class uh5 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xh5 b;

    public /* synthetic */ uh5(xh5 xh5Var, byte b) {
        this.a = b;
        this.b = xh5Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        xh5 xh5Var = this.b;
        switch (b) {
            case 0:
                xh5Var.J0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xh5Var.invalidate();
                break;
            default:
                xh5Var.getClass();
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xh5Var.c = floatValue;
                vf5 vf5Var = xh5Var.k0;
                vf5Var.q3.setAlpha(1.0f - floatValue);
                pe5 pe5Var = vf5Var.D1;
                pe5Var.setAlpha((1.0f - vf5Var.P3.c) * (pe5Var.getTag() != null ? 1.0f : 0.0f));
                vf5Var.t1(vf5Var.o2);
                xh5Var.j();
                break;
        }
    }
}
