// default package

import android.animation.ValueAnimator;
import android.widget.TextView;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class i78 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ t78 b;

    public /* synthetic */ i78(t78 t78Var, byte b) {
        this.a = b;
        this.b = t78Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        t78 t78Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                t78Var.b0 = floatValue;
                t78Var.h(floatValue);
                t78Var.setAlpha(t78Var.b0);
                break;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                b6 b6Var = t78Var.e;
                b6Var.setScaleX(bm.U1(0.8f, 1.0f, floatValue2));
                b6Var.setScaleY(bm.U1(0.8f, 1.0f, floatValue2));
                b6Var.setAlpha(bm.U1(0.0f, 1.0f, floatValue2));
                TextView textView = t78Var.x;
                textView.setScaleX(bm.U1(1.0f, 0.9f, floatValue2));
                textView.setScaleY(bm.U1(1.0f, 0.9f, floatValue2));
                textView.setAlpha(bm.U1(1.0f, 0.0f, floatValue2));
                t78Var.s.setAlpha(bm.U1(0.0f, 1.0f, floatValue2));
                break;
        }
    }
}
