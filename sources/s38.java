// default package

import android.animation.ValueAnimator;
import android.widget.TextView;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class s38 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d48 b;

    public /* synthetic */ s38(d48 d48Var, byte b) {
        this.a = b;
        this.b = d48Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        d48 d48Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                d48Var.b0 = floatValue;
                d48Var.h(floatValue);
                d48Var.setAlpha(d48Var.b0);
                break;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                b6 b6Var = d48Var.e;
                b6Var.setScaleX(ol.S1(0.8f, 1.0f, floatValue2));
                b6Var.setScaleY(ol.S1(0.8f, 1.0f, floatValue2));
                b6Var.setAlpha(ol.S1(0.0f, 1.0f, floatValue2));
                TextView textView = d48Var.x;
                textView.setScaleX(ol.S1(1.0f, 0.9f, floatValue2));
                textView.setScaleY(ol.S1(1.0f, 0.9f, floatValue2));
                textView.setAlpha(ol.S1(1.0f, 0.0f, floatValue2));
                d48Var.s.setAlpha(ol.S1(0.0f, 1.0f, floatValue2));
                break;
        }
    }
}
