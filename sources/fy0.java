// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fy0 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ry0 b;

    public /* synthetic */ fy0(ry0 ry0Var, byte b) {
        this.a = b;
        this.b = ry0Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ry0 ry0Var = this.b;
        switch (b) {
            case 0:
                ry0Var.B0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                iy0 iy0Var = ry0Var.c;
                if (iy0Var != null) {
                    iy0Var.invalidate();
                    break;
                }
                break;
            case 1:
                ry0Var.b0();
                break;
            case 2:
                ry0Var.B0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                iy0 iy0Var2 = ry0Var.c;
                if (iy0Var2 != null) {
                    iy0Var2.invalidate();
                    break;
                }
                break;
            case 3:
                ry0Var.b0();
                break;
            case 4:
                ry0Var.b0();
                break;
            case 5:
                ry0Var.b0();
                break;
            default:
                int intValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                ry0Var.t0(ry0Var.X.intValue(), intValue, intValue);
                break;
        }
    }
}
