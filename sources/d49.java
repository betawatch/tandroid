// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final /* synthetic */ class d49 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ j49 b;

    public /* synthetic */ d49(j49 j49Var, byte b) {
        this.a = b;
        this.b = j49Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        j49 j49Var = this.b;
        switch (b) {
            case 0:
                j49Var.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                j49Var.e();
                break;
            default:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                j49Var.U = floatValue;
                j49Var.r.setUseGyroscope(floatValue);
                break;
        }
    }
}
