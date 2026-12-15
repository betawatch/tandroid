// default package

import android.animation.ValueAnimator;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class a74 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e74 b;

    public /* synthetic */ a74(e74 e74Var, byte b) {
        this.a = b;
        this.b = e74Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        e74 e74Var = this.b;
        switch (b) {
            case 0:
                e74Var.g(bm.c2(e74Var.N, e74Var.k0, e74Var.S.getAnimatedFraction()));
                break;
            case 1:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                e74Var.p0 = floatValue;
                e74Var.setAlpha(floatValue);
                d74 d74Var = e74Var.J;
                if (d74Var != null) {
                    d74Var.setScaleX(Utilities.i(e74Var.p0 * 1.25f, 1.0f, 0.0f) * bm.U1(0.9f, 1.0f, e74Var.l0));
                    e74Var.J.setScaleY(Utilities.i(e74Var.p0 * 1.25f, 1.0f, 0.0f) * bm.U1(0.9f, 1.0f, e74Var.l0));
                    e74Var.J.setAlpha(Math.max(0.0f, e74Var.p0 - 0.8f) * e74Var.l0 * 5.0f);
                }
                e74Var.invalidate();
                break;
            case 2:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                e74Var.l0 = floatValue2;
                d74 d74Var2 = e74Var.J;
                if (d74Var2 != null) {
                    d74Var2.setScaleX(Utilities.i(e74Var.p0 * 1.25f, 1.0f, 0.0f) * bm.U1(0.9f, 1.0f, floatValue2));
                    e74Var.J.setScaleY(Utilities.i(e74Var.p0 * 1.25f, 1.0f, 0.0f) * bm.U1(0.9f, 1.0f, e74Var.l0));
                    e74Var.J.setAlpha(Math.max(0.0f, e74Var.p0 - 0.8f) * e74Var.l0 * 5.0f);
                    break;
                }
                break;
            case 3:
                e74Var.k();
                break;
            case 4:
                e74Var.k();
                break;
            default:
                float c2 = bm.c2(e74Var.k0, e74Var.N, valueAnimator.getAnimatedFraction());
                e74Var.Q = c2;
                e74Var.g(c2);
                break;
        }
    }
}
