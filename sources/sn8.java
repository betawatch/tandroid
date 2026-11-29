// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sn8 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wn8 b;

    public /* synthetic */ sn8(wn8 wn8Var, byte b) {
        this.a = b;
        this.b = wn8Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        wn8 wn8Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wn8Var.I2.getLayoutParams().height = hm.U1(floatValue, wn8Var.J2[0].getHeight(), wn8Var.J2[1].getHeight());
                wn8Var.I2.requestLayout();
                break;
            default:
                wn8Var.B2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wn8Var.c.invalidate();
                break;
        }
    }
}
