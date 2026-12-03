// default package

import android.animation.ValueAnimator;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class g64 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ k64 b;

    public /* synthetic */ g64(k64 k64Var, byte b) {
        this.a = b;
        this.b = k64Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        k64 k64Var = this.b;
        switch (b) {
            case 0:
                k64Var.g(pl.b2(k64Var.N, k64Var.k0, k64Var.S.getAnimatedFraction()));
                break;
            case 1:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                k64Var.p0 = floatValue;
                k64Var.setAlpha(floatValue);
                j64 j64Var = k64Var.J;
                if (j64Var != null) {
                    j64Var.setScaleX(Utilities.i(k64Var.p0 * 1.25f, 1.0f, 0.0f) * pl.T1(0.9f, 1.0f, k64Var.l0));
                    k64Var.J.setScaleY(Utilities.i(k64Var.p0 * 1.25f, 1.0f, 0.0f) * pl.T1(0.9f, 1.0f, k64Var.l0));
                    k64Var.J.setAlpha(Math.max(0.0f, k64Var.p0 - 0.8f) * k64Var.l0 * 5.0f);
                }
                k64Var.invalidate();
                break;
            case 2:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                k64Var.l0 = floatValue2;
                j64 j64Var2 = k64Var.J;
                if (j64Var2 != null) {
                    j64Var2.setScaleX(Utilities.i(k64Var.p0 * 1.25f, 1.0f, 0.0f) * pl.T1(0.9f, 1.0f, floatValue2));
                    k64Var.J.setScaleY(Utilities.i(k64Var.p0 * 1.25f, 1.0f, 0.0f) * pl.T1(0.9f, 1.0f, k64Var.l0));
                    k64Var.J.setAlpha(Math.max(0.0f, k64Var.p0 - 0.8f) * k64Var.l0 * 5.0f);
                    break;
                }
                break;
            case 3:
                k64Var.k();
                break;
            case 4:
                k64Var.k();
                break;
            default:
                float b2 = pl.b2(k64Var.k0, k64Var.N, valueAnimator.getAnimatedFraction());
                k64Var.Q = b2;
                k64Var.g(b2);
                break;
        }
    }
}
