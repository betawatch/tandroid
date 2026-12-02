// default package

import android.animation.ValueAnimator;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class uh9 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yi9 b;

    public /* synthetic */ uh9(yi9 yi9Var, byte b) {
        this.a = b;
        this.b = yi9Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        yi9 yi9Var = this.b;
        switch (b) {
            case 0:
                yi9Var.R = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yi9Var.u0();
                break;
            default:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yi9Var.U = floatValue;
                yi9Var.S.setAlpha(floatValue);
                yi9Var.S.setScaleX(ol.S1(0.6f, 1.0f, floatValue));
                yi9Var.S.setScaleY(ol.S1(0.6f, 1.0f, floatValue));
                yi9Var.S.setVisibility(floatValue > 0.0f ? 0 : 4);
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) yi9Var.S.getLayoutParams();
                layoutParams.rightMargin = ol.V1(floatValue, -yi9Var.S.getMeasuredWidth(), ol.M(-4.0f));
                yi9Var.S.setLayoutParams(layoutParams);
                break;
        }
    }
}
