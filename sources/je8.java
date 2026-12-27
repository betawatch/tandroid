// default package

import android.animation.ValueAnimator;
import android.widget.TextView;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class je8 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ve8 b;

    public /* synthetic */ je8(ve8 ve8Var, byte b) {
        this.a = b;
        this.b = ve8Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ve8 ve8Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ve8Var.e0 = floatValue;
                ve8Var.h(floatValue);
                ve8Var.setAlpha(ve8Var.e0);
                break;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                b6 b6Var = ve8Var.e;
                b6Var.setScaleX(an.V1(0.8f, 1.0f, floatValue2));
                b6Var.setScaleY(an.V1(0.8f, 1.0f, floatValue2));
                b6Var.setAlpha(an.V1(0.0f, 1.0f, floatValue2));
                TextView textView = ve8Var.x;
                textView.setScaleX(an.V1(1.0f, 0.9f, floatValue2));
                textView.setScaleY(an.V1(1.0f, 0.9f, floatValue2));
                textView.setAlpha(an.V1(1.0f, 0.0f, floatValue2));
                ve8Var.s.setAlpha(an.V1(0.0f, 1.0f, floatValue2));
                break;
        }
    }
}
