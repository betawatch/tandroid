// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ut8 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xt8 b;

    public /* synthetic */ ut8(xt8 xt8Var, byte b) {
        this.a = b;
        this.b = xt8Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        xt8 xt8Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xt8Var.H2.getLayoutParams().height = nm.Y1(floatValue, xt8Var.I2[0].getHeight(), xt8Var.I2[1].getHeight());
                xt8Var.H2.requestLayout();
                break;
            default:
                xt8Var.A2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xt8Var.c.invalidate();
                break;
        }
    }
}
