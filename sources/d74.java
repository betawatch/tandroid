// default package

import android.animation.ValueAnimator;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class d74 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ h74 b;

    public /* synthetic */ d74(h74 h74Var, byte b) {
        this.a = b;
        this.b = h74Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        h74 h74Var = this.b;
        switch (b) {
            case 0:
                h74Var.g(bm.c2(h74Var.N, h74Var.k0, h74Var.S.getAnimatedFraction()));
                break;
            case 1:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                h74Var.p0 = floatValue;
                h74Var.setAlpha(floatValue);
                g74 g74Var = h74Var.J;
                if (g74Var != null) {
                    g74Var.setScaleX(Utilities.i(h74Var.p0 * 1.25f, 1.0f, 0.0f) * bm.U1(0.9f, 1.0f, h74Var.l0));
                    h74Var.J.setScaleY(Utilities.i(h74Var.p0 * 1.25f, 1.0f, 0.0f) * bm.U1(0.9f, 1.0f, h74Var.l0));
                    h74Var.J.setAlpha(Math.max(0.0f, h74Var.p0 - 0.8f) * h74Var.l0 * 5.0f);
                }
                h74Var.invalidate();
                break;
            case 2:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                h74Var.l0 = floatValue2;
                g74 g74Var2 = h74Var.J;
                if (g74Var2 != null) {
                    g74Var2.setScaleX(Utilities.i(h74Var.p0 * 1.25f, 1.0f, 0.0f) * bm.U1(0.9f, 1.0f, floatValue2));
                    h74Var.J.setScaleY(Utilities.i(h74Var.p0 * 1.25f, 1.0f, 0.0f) * bm.U1(0.9f, 1.0f, h74Var.l0));
                    h74Var.J.setAlpha(Math.max(0.0f, h74Var.p0 - 0.8f) * h74Var.l0 * 5.0f);
                    break;
                }
                break;
            case 3:
                h74Var.k();
                break;
            case 4:
                h74Var.k();
                break;
            default:
                float c2 = bm.c2(h74Var.k0, h74Var.N, valueAnimator.getAnimatedFraction());
                h74Var.Q = c2;
                h74Var.g(c2);
                break;
        }
    }
}
