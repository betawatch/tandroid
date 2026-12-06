// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final /* synthetic */ class n29 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ s29 b;

    public /* synthetic */ n29(s29 s29Var, byte b) {
        this.a = b;
        this.b = s29Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        s29 s29Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                s29Var.R = floatValue;
                s29Var.r.setUseGyroscope(floatValue);
                break;
            default:
                s29Var.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                s29Var.e();
                break;
        }
    }
}
