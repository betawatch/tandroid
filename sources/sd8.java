// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final /* synthetic */ class sd8 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hf8 b;

    public /* synthetic */ sd8(hf8 hf8Var, byte b) {
        this.a = b;
        this.b = hf8Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        hf8 hf8Var = this.b;
        switch (b) {
            case 0:
                hf8Var.i2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hf8Var.invalidate();
                break;
            case 1:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hf8Var.U2 = floatValue;
                hf8Var.S2.setTransitionProgress(floatValue);
                break;
            default:
                hf8Var.x0(valueAnimator);
                break;
        }
    }
}
