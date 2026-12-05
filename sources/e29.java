// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final /* synthetic */ class e29 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ j29 b;

    public /* synthetic */ e29(j29 j29Var, byte b) {
        this.a = b;
        this.b = j29Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        j29 j29Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                j29Var.R = floatValue;
                j29Var.r.setUseGyroscope(floatValue);
                break;
            default:
                j29Var.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                j29Var.e();
                break;
        }
    }
}
