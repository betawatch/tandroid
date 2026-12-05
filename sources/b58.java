// default package

import android.animation.ValueAnimator;
import android.widget.TextView;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class b58 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ n58 b;

    public /* synthetic */ b58(n58 n58Var, byte b) {
        this.a = b;
        this.b = n58Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        n58 n58Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                n58Var.b0 = floatValue;
                n58Var.h(floatValue);
                n58Var.setAlpha(n58Var.b0);
                break;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                b6 b6Var = n58Var.e;
                b6Var.setScaleX(pl.T1(0.8f, 1.0f, floatValue2));
                b6Var.setScaleY(pl.T1(0.8f, 1.0f, floatValue2));
                b6Var.setAlpha(pl.T1(0.0f, 1.0f, floatValue2));
                TextView textView = n58Var.x;
                textView.setScaleX(pl.T1(1.0f, 0.9f, floatValue2));
                textView.setScaleY(pl.T1(1.0f, 0.9f, floatValue2));
                textView.setAlpha(pl.T1(1.0f, 0.0f, floatValue2));
                n58Var.s.setAlpha(pl.T1(0.0f, 1.0f, floatValue2));
                break;
        }
    }
}
