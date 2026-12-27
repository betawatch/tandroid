// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class bc9 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gc9 b;

    public /* synthetic */ bc9(gc9 gc9Var, byte b) {
        this.a = b;
        this.b = gc9Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        gc9 gc9Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gc9Var.U = floatValue;
                gc9Var.r.setUseGyroscope(floatValue);
                break;
            default:
                gc9Var.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gc9Var.e();
                break;
        }
    }
}
