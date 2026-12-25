// default package

import android.animation.ValueAnimator;
import android.widget.TextView;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class oe8 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ af8 b;

    public /* synthetic */ oe8(af8 af8Var, byte b) {
        this.a = b;
        this.b = af8Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        af8 af8Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                af8Var.e0 = floatValue;
                af8Var.h(floatValue);
                af8Var.setAlpha(af8Var.e0);
                break;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                b6 b6Var = af8Var.e;
                b6Var.setScaleX(cn.V1(0.8f, 1.0f, floatValue2));
                b6Var.setScaleY(cn.V1(0.8f, 1.0f, floatValue2));
                b6Var.setAlpha(cn.V1(0.0f, 1.0f, floatValue2));
                TextView textView = af8Var.x;
                textView.setScaleX(cn.V1(1.0f, 0.9f, floatValue2));
                textView.setScaleY(cn.V1(1.0f, 0.9f, floatValue2));
                textView.setAlpha(cn.V1(1.0f, 0.0f, floatValue2));
                af8Var.s.setAlpha(cn.V1(0.0f, 1.0f, floatValue2));
                break;
        }
    }
}
