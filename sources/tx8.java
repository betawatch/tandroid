// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final /* synthetic */ class tx8 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yx8 b;

    public /* synthetic */ tx8(yx8 yx8Var, byte b) {
        this.a = b;
        this.b = yx8Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        yx8 yx8Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yx8Var.R = floatValue;
                yx8Var.r.setUseGyroscope(floatValue);
                break;
            default:
                yx8Var.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yx8Var.e();
                break;
        }
    }
}
