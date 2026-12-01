// default package

import android.animation.ValueAnimator;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class l54 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p54 b;

    public /* synthetic */ l54(p54 p54Var, byte b) {
        this.a = b;
        this.b = p54Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        p54 p54Var = this.b;
        switch (b) {
            case 0:
                p54Var.g(gl.a2(p54Var.N, p54Var.k0, p54Var.S.getAnimatedFraction()));
                break;
            case 1:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                p54Var.p0 = floatValue;
                p54Var.setAlpha(floatValue);
                o54 o54Var = p54Var.J;
                if (o54Var != null) {
                    o54Var.setScaleX(Utilities.i(p54Var.p0 * 1.25f, 1.0f, 0.0f) * gl.S1(0.9f, 1.0f, p54Var.l0));
                    p54Var.J.setScaleY(Utilities.i(p54Var.p0 * 1.25f, 1.0f, 0.0f) * gl.S1(0.9f, 1.0f, p54Var.l0));
                    p54Var.J.setAlpha(Math.max(0.0f, p54Var.p0 - 0.8f) * p54Var.l0 * 5.0f);
                }
                p54Var.invalidate();
                break;
            case 2:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                p54Var.l0 = floatValue2;
                o54 o54Var2 = p54Var.J;
                if (o54Var2 != null) {
                    o54Var2.setScaleX(Utilities.i(p54Var.p0 * 1.25f, 1.0f, 0.0f) * gl.S1(0.9f, 1.0f, floatValue2));
                    p54Var.J.setScaleY(Utilities.i(p54Var.p0 * 1.25f, 1.0f, 0.0f) * gl.S1(0.9f, 1.0f, p54Var.l0));
                    p54Var.J.setAlpha(Math.max(0.0f, p54Var.p0 - 0.8f) * p54Var.l0 * 5.0f);
                    break;
                }
                break;
            case 3:
                p54Var.k();
                break;
            case 4:
                p54Var.k();
                break;
            default:
                float a2 = gl.a2(p54Var.k0, p54Var.N, valueAnimator.getAnimatedFraction());
                p54Var.Q = a2;
                p54Var.g(a2);
                break;
        }
    }
}
