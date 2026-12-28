// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ry0 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dz0 b;

    public /* synthetic */ ry0(dz0 dz0Var, byte b) {
        this.a = b;
        this.b = dz0Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        dz0 dz0Var = this.b;
        switch (b) {
            case 0:
                dz0Var.E0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                uy0 uy0Var = dz0Var.c;
                if (uy0Var != null) {
                    uy0Var.invalidate();
                    break;
                }
                break;
            case 1:
                dz0Var.c0();
                break;
            case 2:
                dz0Var.E0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                uy0 uy0Var2 = dz0Var.c;
                if (uy0Var2 != null) {
                    uy0Var2.invalidate();
                    break;
                }
                break;
            case 3:
                dz0Var.c0();
                break;
            case 4:
                dz0Var.c0();
                break;
            case 5:
                dz0Var.c0();
                break;
            default:
                int intValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                dz0Var.t0(dz0Var.a0.intValue(), intValue, intValue);
                break;
        }
    }
}
