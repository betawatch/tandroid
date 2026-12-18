// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class nb9 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sb9 b;

    public /* synthetic */ nb9(sb9 sb9Var, byte b) {
        this.a = b;
        this.b = sb9Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        sb9 sb9Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                sb9Var.U = floatValue;
                sb9Var.r.setUseGyroscope(floatValue);
                break;
            default:
                sb9Var.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                sb9Var.e();
                break;
        }
    }
}
