// default package

import android.animation.ValueAnimator;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class eh9 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ii9 b;

    public /* synthetic */ eh9(ii9 ii9Var, byte b) {
        this.a = b;
        this.b = ii9Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ii9 ii9Var = this.b;
        switch (b) {
            case 0:
                ii9Var.R = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ii9Var.u0();
                break;
            default:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ii9Var.U = floatValue;
                ii9Var.S.setAlpha(floatValue);
                ii9Var.S.setScaleX(gl.S1(0.6f, 1.0f, floatValue));
                ii9Var.S.setScaleY(gl.S1(0.6f, 1.0f, floatValue));
                ii9Var.S.setVisibility(floatValue > 0.0f ? 0 : 4);
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) ii9Var.S.getLayoutParams();
                layoutParams.rightMargin = gl.V1(floatValue, -ii9Var.S.getMeasuredWidth(), gl.M(-4.0f));
                ii9Var.S.setLayoutParams(layoutParams);
                break;
        }
    }
}
