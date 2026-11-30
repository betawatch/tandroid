// default package

import android.animation.ValueAnimator;
import android.widget.TextView;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class s08 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e18 b;

    public /* synthetic */ s08(e18 e18Var, byte b) {
        this.a = b;
        this.b = e18Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        e18 e18Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                e18Var.b0 = floatValue;
                e18Var.h(floatValue);
                e18Var.setAlpha(e18Var.b0);
                break;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                b6 b6Var = e18Var.e;
                b6Var.setScaleX(gl.S1(0.8f, 1.0f, floatValue2));
                b6Var.setScaleY(gl.S1(0.8f, 1.0f, floatValue2));
                b6Var.setAlpha(gl.S1(0.0f, 1.0f, floatValue2));
                TextView textView = e18Var.x;
                textView.setScaleX(gl.S1(1.0f, 0.9f, floatValue2));
                textView.setScaleY(gl.S1(1.0f, 0.9f, floatValue2));
                textView.setAlpha(gl.S1(1.0f, 0.0f, floatValue2));
                e18Var.s.setAlpha(gl.S1(0.0f, 1.0f, floatValue2));
                break;
        }
    }
}
