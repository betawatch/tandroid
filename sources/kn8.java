// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kn8 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ on8 b;

    public /* synthetic */ kn8(on8 on8Var, byte b) {
        this.a = b;
        this.b = on8Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        on8 on8Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                on8Var.I2.getLayoutParams().height = gl.V1(floatValue, on8Var.J2[0].getHeight(), on8Var.J2[1].getHeight());
                on8Var.I2.requestLayout();
                break;
            default:
                on8Var.B2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                on8Var.c.invalidate();
                break;
        }
    }
}
