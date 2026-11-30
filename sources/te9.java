// default package

import android.animation.ValueAnimator;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class te9 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xf9 b;

    public /* synthetic */ te9(xf9 xf9Var, byte b) {
        this.a = b;
        this.b = xf9Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        xf9 xf9Var = this.b;
        switch (b) {
            case 0:
                xf9Var.R = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xf9Var.s0();
                break;
            default:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xf9Var.U = floatValue;
                xf9Var.S.setAlpha(floatValue);
                xf9Var.S.setScaleX(gl.S1(0.6f, 1.0f, floatValue));
                xf9Var.S.setScaleY(gl.S1(0.6f, 1.0f, floatValue));
                xf9Var.S.setVisibility(floatValue > 0.0f ? 0 : 4);
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) xf9Var.S.getLayoutParams();
                layoutParams.rightMargin = gl.V1(floatValue, -xf9Var.S.getMeasuredWidth(), gl.M(-4.0f));
                xf9Var.S.setLayoutParams(layoutParams);
                break;
        }
    }
}
