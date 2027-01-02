// default package

import android.animation.ValueAnimator;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class u34 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ y34 b;

    public /* synthetic */ u34(y34 y34Var, byte b) {
        this.a = b;
        this.b = y34Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        y34 y34Var = this.b;
        switch (b) {
            case 0:
                y34Var.g(pm.d2(y34Var.Q, y34Var.n0, y34Var.V.getAnimatedFraction()));
                break;
            case 1:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                y34Var.s0 = floatValue;
                y34Var.setAlpha(floatValue);
                x34 x34Var = y34Var.M;
                if (x34Var != null) {
                    x34Var.setScaleX(Utilities.i(y34Var.s0 * 1.25f, 1.0f, 0.0f) * pm.V1(0.9f, 1.0f, y34Var.o0));
                    y34Var.M.setScaleY(Utilities.i(y34Var.s0 * 1.25f, 1.0f, 0.0f) * pm.V1(0.9f, 1.0f, y34Var.o0));
                    y34Var.M.setAlpha(Math.max(0.0f, y34Var.s0 - 0.8f) * y34Var.o0 * 5.0f);
                }
                y34Var.invalidate();
                break;
            case 2:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                y34Var.o0 = floatValue2;
                x34 x34Var2 = y34Var.M;
                if (x34Var2 != null) {
                    x34Var2.setScaleX(Utilities.i(y34Var.s0 * 1.25f, 1.0f, 0.0f) * pm.V1(0.9f, 1.0f, floatValue2));
                    y34Var.M.setScaleY(Utilities.i(y34Var.s0 * 1.25f, 1.0f, 0.0f) * pm.V1(0.9f, 1.0f, y34Var.o0));
                    y34Var.M.setAlpha(Math.max(0.0f, y34Var.s0 - 0.8f) * y34Var.o0 * 5.0f);
                    break;
                }
                break;
            case 3:
                y34Var.k();
                break;
            case 4:
                y34Var.k();
                break;
            default:
                float d2 = pm.d2(y34Var.n0, y34Var.Q, valueAnimator.getAnimatedFraction());
                y34Var.T = d2;
                y34Var.g(d2);
                break;
        }
    }
}
