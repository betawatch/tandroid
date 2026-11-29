// default package

import android.animation.ValueAnimator;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class i54 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ m54 b;

    public /* synthetic */ i54(m54 m54Var, byte b) {
        this.a = b;
        this.b = m54Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        m54 m54Var = this.b;
        switch (b) {
            case 0:
                m54Var.g(hm.Z1(m54Var.N, m54Var.k0, m54Var.S.getAnimatedFraction()));
                break;
            case 1:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                m54Var.p0 = floatValue;
                m54Var.setAlpha(floatValue);
                l54 l54Var = m54Var.J;
                if (l54Var != null) {
                    l54Var.setScaleX(Utilities.i(m54Var.p0 * 1.25f, 1.0f, 0.0f) * hm.R1(0.9f, 1.0f, m54Var.l0));
                    m54Var.J.setScaleY(Utilities.i(m54Var.p0 * 1.25f, 1.0f, 0.0f) * hm.R1(0.9f, 1.0f, m54Var.l0));
                    m54Var.J.setAlpha(Math.max(0.0f, m54Var.p0 - 0.8f) * m54Var.l0 * 5.0f);
                }
                m54Var.invalidate();
                break;
            case 2:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                m54Var.l0 = floatValue2;
                l54 l54Var2 = m54Var.J;
                if (l54Var2 != null) {
                    l54Var2.setScaleX(Utilities.i(m54Var.p0 * 1.25f, 1.0f, 0.0f) * hm.R1(0.9f, 1.0f, floatValue2));
                    m54Var.J.setScaleY(Utilities.i(m54Var.p0 * 1.25f, 1.0f, 0.0f) * hm.R1(0.9f, 1.0f, m54Var.l0));
                    m54Var.J.setAlpha(Math.max(0.0f, m54Var.p0 - 0.8f) * m54Var.l0 * 5.0f);
                    break;
                }
                break;
            case 3:
                m54Var.k();
                break;
            case 4:
                m54Var.k();
                break;
            default:
                float Z1 = hm.Z1(m54Var.k0, m54Var.N, valueAnimator.getAnimatedFraction());
                m54Var.Q = Z1;
                m54Var.g(Z1);
                break;
        }
    }
}
