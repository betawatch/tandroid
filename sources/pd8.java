// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class pd8 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ef8 b;

    public /* synthetic */ pd8(ef8 ef8Var, byte b) {
        this.a = b;
        this.b = ef8Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ef8 ef8Var = this.b;
        switch (b) {
            case 0:
                ef8Var.i2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ef8Var.invalidate();
                break;
            case 1:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ef8Var.U2 = floatValue;
                ef8Var.S2.setTransitionProgress(floatValue);
                break;
            default:
                ef8Var.x0(valueAnimator);
                break;
        }
    }
}
