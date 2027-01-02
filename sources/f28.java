// default package

import android.animation.ValueAnimator;
import android.widget.TextView;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class f28 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ q28 b;

    public /* synthetic */ f28(q28 q28Var, byte b) {
        this.a = b;
        this.b = q28Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        q28 q28Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                q28Var.e0 = floatValue;
                q28Var.h(floatValue);
                q28Var.setAlpha(q28Var.e0);
                break;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                c6 c6Var = q28Var.e;
                c6Var.setScaleX(pm.V1(0.8f, 1.0f, floatValue2));
                c6Var.setScaleY(pm.V1(0.8f, 1.0f, floatValue2));
                c6Var.setAlpha(pm.V1(0.0f, 1.0f, floatValue2));
                TextView textView = q28Var.x;
                textView.setScaleX(pm.V1(1.0f, 0.9f, floatValue2));
                textView.setScaleY(pm.V1(1.0f, 0.9f, floatValue2));
                textView.setAlpha(pm.V1(1.0f, 0.0f, floatValue2));
                q28Var.s.setAlpha(pm.V1(0.0f, 1.0f, floatValue2));
                break;
        }
    }
}
