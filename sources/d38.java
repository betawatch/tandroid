// default package

import android.animation.ValueAnimator;
import android.widget.TextView;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class d38 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o38 b;

    public /* synthetic */ d38(o38 o38Var, byte b) {
        this.a = b;
        this.b = o38Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        o38 o38Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                o38Var.b0 = floatValue;
                o38Var.h(floatValue);
                o38Var.setAlpha(o38Var.b0);
                break;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                b6 b6Var = o38Var.e;
                b6Var.setScaleX(gl.S1(0.8f, 1.0f, floatValue2));
                b6Var.setScaleY(gl.S1(0.8f, 1.0f, floatValue2));
                b6Var.setAlpha(gl.S1(0.0f, 1.0f, floatValue2));
                TextView textView = o38Var.x;
                textView.setScaleX(gl.S1(1.0f, 0.9f, floatValue2));
                textView.setScaleY(gl.S1(1.0f, 0.9f, floatValue2));
                textView.setAlpha(gl.S1(1.0f, 0.0f, floatValue2));
                o38Var.s.setAlpha(gl.S1(0.0f, 1.0f, floatValue2));
                break;
        }
    }
}
