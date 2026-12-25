// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class fc9 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kc9 b;

    public /* synthetic */ fc9(kc9 kc9Var, byte b) {
        this.a = b;
        this.b = kc9Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        kc9 kc9Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                kc9Var.U = floatValue;
                kc9Var.r.setUseGyroscope(floatValue);
                break;
            default:
                kc9Var.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                kc9Var.e();
                break;
        }
    }
}
