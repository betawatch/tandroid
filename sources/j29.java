// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class j29 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ n29 b;

    public /* synthetic */ j29(n29 n29Var, byte b) {
        this.a = b;
        this.b = n29Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        n29 n29Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                n29Var.H2.getLayoutParams().height = cn.Y1(floatValue, n29Var.I2[0].getHeight(), n29Var.I2[1].getHeight());
                n29Var.H2.requestLayout();
                break;
            default:
                n29Var.A2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                n29Var.c.invalidate();
                break;
        }
    }
}
