// default package

import android.animation.ValueAnimator;
import android.widget.TextView;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class t38 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e48 b;

    public /* synthetic */ t38(e48 e48Var, byte b) {
        this.a = b;
        this.b = e48Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        e48 e48Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                e48Var.b0 = floatValue;
                e48Var.h(floatValue);
                e48Var.setAlpha(e48Var.b0);
                break;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                b6 b6Var = e48Var.e;
                b6Var.setScaleX(ol.S1(0.8f, 1.0f, floatValue2));
                b6Var.setScaleY(ol.S1(0.8f, 1.0f, floatValue2));
                b6Var.setAlpha(ol.S1(0.0f, 1.0f, floatValue2));
                TextView textView = e48Var.x;
                textView.setScaleX(ol.S1(1.0f, 0.9f, floatValue2));
                textView.setScaleY(ol.S1(1.0f, 0.9f, floatValue2));
                textView.setAlpha(ol.S1(1.0f, 0.0f, floatValue2));
                e48Var.s.setAlpha(ol.S1(0.0f, 1.0f, floatValue2));
                break;
        }
    }
}
