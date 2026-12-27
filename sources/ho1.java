// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ho1 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qx1 b;
    public final /* synthetic */ yn1 c;

    public /* synthetic */ ho1(qx1 qx1Var, yn1 yn1Var, byte b) {
        this.a = b;
        this.b = qx1Var;
        this.c = yn1Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        yn1 yn1Var = this.c;
        qx1 qx1Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qx1Var.ja = an.M(30.0f) * floatValue;
                qx1Var.W7();
                yn1Var.setAlpha(floatValue);
                break;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qx1Var.ja = an.M(30.0f) * floatValue2;
                qx1Var.W7();
                qx1Var.Y7();
                yn1Var.setAlpha(floatValue2);
                break;
        }
    }
}
