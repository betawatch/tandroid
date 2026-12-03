// default package

import android.animation.ValueAnimator;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class th9 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xi9 b;

    public /* synthetic */ th9(xi9 xi9Var, byte b) {
        this.a = b;
        this.b = xi9Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        xi9 xi9Var = this.b;
        switch (b) {
            case 0:
                xi9Var.R = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xi9Var.u0();
                break;
            default:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xi9Var.U = floatValue;
                xi9Var.S.setAlpha(floatValue);
                xi9Var.S.setScaleX(ol.S1(0.6f, 1.0f, floatValue));
                xi9Var.S.setScaleY(ol.S1(0.6f, 1.0f, floatValue));
                xi9Var.S.setVisibility(floatValue > 0.0f ? 0 : 4);
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) xi9Var.S.getLayoutParams();
                layoutParams.rightMargin = ol.V1(floatValue, -xi9Var.S.getMeasuredWidth(), ol.M(-4.0f));
                xi9Var.S.setLayoutParams(layoutParams);
                break;
        }
    }
}
