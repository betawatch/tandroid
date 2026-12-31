// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final /* synthetic */ class p09 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ u09 b;

    public /* synthetic */ p09(u09 u09Var, byte b) {
        this.a = b;
        this.b = u09Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        u09 u09Var = this.b;
        switch (b) {
            case 0:
                u09Var.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                u09Var.e();
                break;
            default:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                u09Var.U = floatValue;
                u09Var.r.setUseGyroscope(floatValue);
                break;
        }
    }
}
