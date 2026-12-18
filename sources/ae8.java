// default package

import android.animation.ValueAnimator;
import android.widget.TextView;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ae8 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ me8 b;

    public /* synthetic */ ae8(me8 me8Var, byte b) {
        this.a = b;
        this.b = me8Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        me8 me8Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                me8Var.e0 = floatValue;
                me8Var.h(floatValue);
                me8Var.setAlpha(me8Var.e0);
                break;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                b6 b6Var = me8Var.e;
                b6Var.setScaleX(cm.U1(0.8f, 1.0f, floatValue2));
                b6Var.setScaleY(cm.U1(0.8f, 1.0f, floatValue2));
                b6Var.setAlpha(cm.U1(0.0f, 1.0f, floatValue2));
                TextView textView = me8Var.x;
                textView.setScaleX(cm.U1(1.0f, 0.9f, floatValue2));
                textView.setScaleY(cm.U1(1.0f, 0.9f, floatValue2));
                textView.setAlpha(cm.U1(1.0f, 0.0f, floatValue2));
                me8Var.s.setAlpha(cm.U1(0.0f, 1.0f, floatValue2));
                break;
        }
    }
}
