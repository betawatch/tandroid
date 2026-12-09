// default package

import android.animation.ValueAnimator;
import android.widget.TextView;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class q68 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ b78 b;

    public /* synthetic */ q68(b78 b78Var, byte b) {
        this.a = b;
        this.b = b78Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        b78 b78Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                b78Var.b0 = floatValue;
                b78Var.h(floatValue);
                b78Var.setAlpha(b78Var.b0);
                break;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                b6 b6Var = b78Var.e;
                b6Var.setScaleX(bm.U1(0.8f, 1.0f, floatValue2));
                b6Var.setScaleY(bm.U1(0.8f, 1.0f, floatValue2));
                b6Var.setAlpha(bm.U1(0.0f, 1.0f, floatValue2));
                TextView textView = b78Var.x;
                textView.setScaleX(bm.U1(1.0f, 0.9f, floatValue2));
                textView.setScaleY(bm.U1(1.0f, 0.9f, floatValue2));
                textView.setAlpha(bm.U1(1.0f, 0.0f, floatValue2));
                b78Var.s.setAlpha(bm.U1(0.0f, 1.0f, floatValue2));
                break;
        }
    }
}
