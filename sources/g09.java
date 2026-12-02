// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes3.dex */
public final /* synthetic */ class g09 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l09 b;

    public /* synthetic */ g09(l09 l09Var, byte b) {
        this.a = b;
        this.b = l09Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        l09 l09Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                l09Var.R = floatValue;
                l09Var.r.setUseGyroscope(floatValue);
                break;
            default:
                l09Var.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                l09Var.e();
                break;
        }
    }
}
