// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qn1 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zw1 b;
    public final /* synthetic */ hn1 c;

    public /* synthetic */ qn1(zw1 zw1Var, hn1 hn1Var, byte b) {
        this.a = b;
        this.b = zw1Var;
        this.c = hn1Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        hn1 hn1Var = this.c;
        zw1 zw1Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zw1Var.ga = cm.M(30.0f) * floatValue;
                zw1Var.R7();
                hn1Var.setAlpha(floatValue);
                break;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zw1Var.ga = cm.M(30.0f) * floatValue2;
                zw1Var.R7();
                zw1Var.T7();
                hn1Var.setAlpha(floatValue2);
                break;
        }
    }
}
