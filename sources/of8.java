// default package

import android.animation.ValueAnimator;
import android.widget.TextView;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class of8 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ag8 b;

    public /* synthetic */ of8(ag8 ag8Var, byte b) {
        this.a = b;
        this.b = ag8Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ag8 ag8Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ag8Var.e0 = floatValue;
                ag8Var.h(floatValue);
                ag8Var.setAlpha(ag8Var.e0);
                break;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                b6 b6Var = ag8Var.e;
                b6Var.setScaleX(cn.V1(0.8f, 1.0f, floatValue2));
                b6Var.setScaleY(cn.V1(0.8f, 1.0f, floatValue2));
                b6Var.setAlpha(cn.V1(0.0f, 1.0f, floatValue2));
                TextView textView = ag8Var.x;
                textView.setScaleX(cn.V1(1.0f, 0.9f, floatValue2));
                textView.setScaleY(cn.V1(1.0f, 0.9f, floatValue2));
                textView.setAlpha(cn.V1(1.0f, 0.0f, floatValue2));
                ag8Var.s.setAlpha(cn.V1(0.0f, 1.0f, floatValue2));
                break;
        }
    }
}
