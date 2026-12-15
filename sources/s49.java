// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class s49 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ x49 b;

    public /* synthetic */ s49(x49 x49Var, byte b) {
        this.a = b;
        this.b = x49Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        x49 x49Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                x49Var.R = floatValue;
                x49Var.r.setUseGyroscope(floatValue);
                break;
            default:
                x49Var.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                x49Var.e();
                break;
        }
    }
}
