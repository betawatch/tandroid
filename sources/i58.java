// default package

import android.animation.ValueAnimator;
import android.widget.TextView;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class i58 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ v58 b;

    public /* synthetic */ i58(v58 v58Var, byte b) {
        this.a = b;
        this.b = v58Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        v58 v58Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                v58Var.b0 = floatValue;
                v58Var.h(floatValue);
                v58Var.setAlpha(v58Var.b0);
                break;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                b6 b6Var = v58Var.e;
                b6Var.setScaleX(ul.T1(0.8f, 1.0f, floatValue2));
                b6Var.setScaleY(ul.T1(0.8f, 1.0f, floatValue2));
                b6Var.setAlpha(ul.T1(0.0f, 1.0f, floatValue2));
                TextView textView = v58Var.x;
                textView.setScaleX(ul.T1(1.0f, 0.9f, floatValue2));
                textView.setScaleY(ul.T1(1.0f, 0.9f, floatValue2));
                textView.setAlpha(ul.T1(1.0f, 0.0f, floatValue2));
                v58Var.s.setAlpha(ul.T1(0.0f, 1.0f, floatValue2));
                break;
        }
    }
}
