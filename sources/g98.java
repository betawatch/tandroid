// default package

import android.animation.ValueAnimator;
import android.widget.TextView;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class g98 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ r98 b;

    public /* synthetic */ g98(r98 r98Var, byte b) {
        this.a = b;
        this.b = r98Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        r98 r98Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                r98Var.e0 = floatValue;
                r98Var.h(floatValue);
                r98Var.setAlpha(r98Var.e0);
                break;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                a6 a6Var = r98Var.e;
                a6Var.setScaleX(nm.V1(0.8f, 1.0f, floatValue2));
                a6Var.setScaleY(nm.V1(0.8f, 1.0f, floatValue2));
                a6Var.setAlpha(nm.V1(0.0f, 1.0f, floatValue2));
                TextView textView = r98Var.x;
                textView.setScaleX(nm.V1(1.0f, 0.9f, floatValue2));
                textView.setScaleY(nm.V1(1.0f, 0.9f, floatValue2));
                textView.setAlpha(nm.V1(1.0f, 0.0f, floatValue2));
                r98Var.s.setAlpha(nm.V1(0.0f, 1.0f, floatValue2));
                break;
        }
    }
}
