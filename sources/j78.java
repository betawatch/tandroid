// default package

import android.animation.ValueAnimator;
import android.widget.TextView;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class j78 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ u78 b;

    public /* synthetic */ j78(u78 u78Var, byte b) {
        this.a = b;
        this.b = u78Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        u78 u78Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                u78Var.b0 = floatValue;
                u78Var.h(floatValue);
                u78Var.setAlpha(u78Var.b0);
                break;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                b6 b6Var = u78Var.e;
                b6Var.setScaleX(bm.U1(0.8f, 1.0f, floatValue2));
                b6Var.setScaleY(bm.U1(0.8f, 1.0f, floatValue2));
                b6Var.setAlpha(bm.U1(0.0f, 1.0f, floatValue2));
                TextView textView = u78Var.x;
                textView.setScaleX(bm.U1(1.0f, 0.9f, floatValue2));
                textView.setScaleY(bm.U1(1.0f, 0.9f, floatValue2));
                textView.setAlpha(bm.U1(1.0f, 0.0f, floatValue2));
                u78Var.s.setAlpha(bm.U1(0.0f, 1.0f, floatValue2));
                break;
        }
    }
}
