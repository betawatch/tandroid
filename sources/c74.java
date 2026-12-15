// default package

import android.animation.ValueAnimator;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class c74 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ g74 b;

    public /* synthetic */ c74(g74 g74Var, byte b) {
        this.a = b;
        this.b = g74Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        g74 g74Var = this.b;
        switch (b) {
            case 0:
                g74Var.g(bm.c2(g74Var.N, g74Var.k0, g74Var.S.getAnimatedFraction()));
                break;
            case 1:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                g74Var.p0 = floatValue;
                g74Var.setAlpha(floatValue);
                f74 f74Var = g74Var.J;
                if (f74Var != null) {
                    f74Var.setScaleX(Utilities.i(g74Var.p0 * 1.25f, 1.0f, 0.0f) * bm.U1(0.9f, 1.0f, g74Var.l0));
                    g74Var.J.setScaleY(Utilities.i(g74Var.p0 * 1.25f, 1.0f, 0.0f) * bm.U1(0.9f, 1.0f, g74Var.l0));
                    g74Var.J.setAlpha(Math.max(0.0f, g74Var.p0 - 0.8f) * g74Var.l0 * 5.0f);
                }
                g74Var.invalidate();
                break;
            case 2:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                g74Var.l0 = floatValue2;
                f74 f74Var2 = g74Var.J;
                if (f74Var2 != null) {
                    f74Var2.setScaleX(Utilities.i(g74Var.p0 * 1.25f, 1.0f, 0.0f) * bm.U1(0.9f, 1.0f, floatValue2));
                    g74Var.J.setScaleY(Utilities.i(g74Var.p0 * 1.25f, 1.0f, 0.0f) * bm.U1(0.9f, 1.0f, g74Var.l0));
                    g74Var.J.setAlpha(Math.max(0.0f, g74Var.p0 - 0.8f) * g74Var.l0 * 5.0f);
                    break;
                }
                break;
            case 3:
                g74Var.k();
                break;
            case 4:
                g74Var.k();
                break;
            default:
                float c2 = bm.c2(g74Var.k0, g74Var.N, valueAnimator.getAnimatedFraction());
                g74Var.Q = c2;
                g74Var.g(c2);
                break;
        }
    }
}
