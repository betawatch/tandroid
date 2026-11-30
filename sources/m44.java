// default package

import android.animation.ValueAnimator;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class m44 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ q44 b;

    public /* synthetic */ m44(q44 q44Var, byte b) {
        this.a = b;
        this.b = q44Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        q44 q44Var = this.b;
        switch (b) {
            case 0:
                q44Var.g(gl.a2(q44Var.N, q44Var.k0, q44Var.S.getAnimatedFraction()));
                break;
            case 1:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                q44Var.p0 = floatValue;
                q44Var.setAlpha(floatValue);
                p44 p44Var = q44Var.J;
                if (p44Var != null) {
                    p44Var.setScaleX(Utilities.i(q44Var.p0 * 1.25f, 1.0f, 0.0f) * gl.S1(0.9f, 1.0f, q44Var.l0));
                    q44Var.J.setScaleY(Utilities.i(q44Var.p0 * 1.25f, 1.0f, 0.0f) * gl.S1(0.9f, 1.0f, q44Var.l0));
                    q44Var.J.setAlpha(Math.max(0.0f, q44Var.p0 - 0.8f) * q44Var.l0 * 5.0f);
                }
                q44Var.invalidate();
                break;
            case 2:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                q44Var.l0 = floatValue2;
                p44 p44Var2 = q44Var.J;
                if (p44Var2 != null) {
                    p44Var2.setScaleX(Utilities.i(q44Var.p0 * 1.25f, 1.0f, 0.0f) * gl.S1(0.9f, 1.0f, floatValue2));
                    q44Var.J.setScaleY(Utilities.i(q44Var.p0 * 1.25f, 1.0f, 0.0f) * gl.S1(0.9f, 1.0f, q44Var.l0));
                    q44Var.J.setAlpha(Math.max(0.0f, q44Var.p0 - 0.8f) * q44Var.l0 * 5.0f);
                    break;
                }
                break;
            case 3:
                q44Var.k();
                break;
            case 4:
                q44Var.k();
                break;
            default:
                float a2 = gl.a2(q44Var.k0, q44Var.N, valueAnimator.getAnimatedFraction());
                q44Var.Q = a2;
                q44Var.g(a2);
                break;
        }
    }
}
