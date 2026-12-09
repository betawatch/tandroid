// default package

import android.animation.ValueAnimator;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class n64 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ r64 b;

    public /* synthetic */ n64(r64 r64Var, byte b) {
        this.a = b;
        this.b = r64Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        r64 r64Var = this.b;
        switch (b) {
            case 0:
                r64Var.g(bm.c2(r64Var.N, r64Var.k0, r64Var.S.getAnimatedFraction()));
                break;
            case 1:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                r64Var.p0 = floatValue;
                r64Var.setAlpha(floatValue);
                q64 q64Var = r64Var.J;
                if (q64Var != null) {
                    q64Var.setScaleX(Utilities.i(r64Var.p0 * 1.25f, 1.0f, 0.0f) * bm.U1(0.9f, 1.0f, r64Var.l0));
                    r64Var.J.setScaleY(Utilities.i(r64Var.p0 * 1.25f, 1.0f, 0.0f) * bm.U1(0.9f, 1.0f, r64Var.l0));
                    r64Var.J.setAlpha(Math.max(0.0f, r64Var.p0 - 0.8f) * r64Var.l0 * 5.0f);
                }
                r64Var.invalidate();
                break;
            case 2:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                r64Var.l0 = floatValue2;
                q64 q64Var2 = r64Var.J;
                if (q64Var2 != null) {
                    q64Var2.setScaleX(Utilities.i(r64Var.p0 * 1.25f, 1.0f, 0.0f) * bm.U1(0.9f, 1.0f, floatValue2));
                    r64Var.J.setScaleY(Utilities.i(r64Var.p0 * 1.25f, 1.0f, 0.0f) * bm.U1(0.9f, 1.0f, r64Var.l0));
                    r64Var.J.setAlpha(Math.max(0.0f, r64Var.p0 - 0.8f) * r64Var.l0 * 5.0f);
                    break;
                }
                break;
            case 3:
                r64Var.k();
                break;
            case 4:
                r64Var.k();
                break;
            default:
                float c2 = bm.c2(r64Var.k0, r64Var.N, valueAnimator.getAnimatedFraction());
                r64Var.Q = c2;
                r64Var.g(c2);
                break;
        }
    }
}
