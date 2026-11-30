// default package

import android.animation.ValueAnimator;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class p44 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ t44 b;

    public /* synthetic */ p44(t44 t44Var, byte b) {
        this.a = b;
        this.b = t44Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        t44 t44Var = this.b;
        switch (b) {
            case 0:
                t44Var.g(hl.a2(t44Var.N, t44Var.k0, t44Var.S.getAnimatedFraction()));
                break;
            case 1:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                t44Var.p0 = floatValue;
                t44Var.setAlpha(floatValue);
                s44 s44Var = t44Var.J;
                if (s44Var != null) {
                    s44Var.setScaleX(Utilities.i(t44Var.p0 * 1.25f, 1.0f, 0.0f) * hl.S1(0.9f, 1.0f, t44Var.l0));
                    t44Var.J.setScaleY(Utilities.i(t44Var.p0 * 1.25f, 1.0f, 0.0f) * hl.S1(0.9f, 1.0f, t44Var.l0));
                    t44Var.J.setAlpha(Math.max(0.0f, t44Var.p0 - 0.8f) * t44Var.l0 * 5.0f);
                }
                t44Var.invalidate();
                break;
            case 2:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                t44Var.l0 = floatValue2;
                s44 s44Var2 = t44Var.J;
                if (s44Var2 != null) {
                    s44Var2.setScaleX(Utilities.i(t44Var.p0 * 1.25f, 1.0f, 0.0f) * hl.S1(0.9f, 1.0f, floatValue2));
                    t44Var.J.setScaleY(Utilities.i(t44Var.p0 * 1.25f, 1.0f, 0.0f) * hl.S1(0.9f, 1.0f, t44Var.l0));
                    t44Var.J.setAlpha(Math.max(0.0f, t44Var.p0 - 0.8f) * t44Var.l0 * 5.0f);
                    break;
                }
                break;
            case 3:
                t44Var.k();
                break;
            case 4:
                t44Var.k();
                break;
            default:
                float a2 = hl.a2(t44Var.k0, t44Var.N, valueAnimator.getAnimatedFraction());
                t44Var.Q = a2;
                t44Var.g(a2);
                break;
        }
    }
}
