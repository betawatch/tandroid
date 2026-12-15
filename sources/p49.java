// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final /* synthetic */ class p49 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ u49 b;

    public /* synthetic */ p49(u49 u49Var, byte b) {
        this.a = b;
        this.b = u49Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        u49 u49Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                u49Var.R = floatValue;
                u49Var.r.setUseGyroscope(floatValue);
                break;
            default:
                u49Var.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                u49Var.e();
                break;
        }
    }
}
