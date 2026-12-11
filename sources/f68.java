// default package

import android.animation.ValueAnimator;
import android.widget.TextView;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class f68 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ q68 b;

    public /* synthetic */ f68(q68 q68Var, byte b) {
        this.a = b;
        this.b = q68Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        q68 q68Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                q68Var.b0 = floatValue;
                q68Var.h(floatValue);
                q68Var.setAlpha(q68Var.b0);
                break;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                b6 b6Var = q68Var.e;
                b6Var.setScaleX(am.U1(0.8f, 1.0f, floatValue2));
                b6Var.setScaleY(am.U1(0.8f, 1.0f, floatValue2));
                b6Var.setAlpha(am.U1(0.0f, 1.0f, floatValue2));
                TextView textView = q68Var.x;
                textView.setScaleX(am.U1(1.0f, 0.9f, floatValue2));
                textView.setScaleY(am.U1(1.0f, 0.9f, floatValue2));
                textView.setAlpha(am.U1(1.0f, 0.0f, floatValue2));
                q68Var.s.setAlpha(am.U1(0.0f, 1.0f, floatValue2));
                break;
        }
    }
}
