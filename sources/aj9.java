// default package

import android.animation.ValueAnimator;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class aj9 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ek9 b;

    public /* synthetic */ aj9(ek9 ek9Var, byte b) {
        this.a = b;
        this.b = ek9Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ek9 ek9Var = this.b;
        switch (b) {
            case 0:
                ek9Var.R = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ek9Var.u0();
                break;
            default:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ek9Var.U = floatValue;
                ek9Var.S.setAlpha(floatValue);
                ek9Var.S.setScaleX(pl.T1(0.6f, 1.0f, floatValue));
                ek9Var.S.setScaleY(pl.T1(0.6f, 1.0f, floatValue));
                ek9Var.S.setVisibility(floatValue > 0.0f ? 0 : 4);
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) ek9Var.S.getLayoutParams();
                layoutParams.rightMargin = pl.W1(floatValue, -ek9Var.S.getMeasuredWidth(), pl.M(-4.0f));
                ek9Var.S.setLayoutParams(layoutParams);
                break;
        }
    }
}
