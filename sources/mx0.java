// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mx0 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yx0 b;

    public /* synthetic */ mx0(yx0 yx0Var, byte b) {
        this.a = b;
        this.b = yx0Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        yx0 yx0Var = this.b;
        switch (b) {
            case 0:
                yx0Var.B0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                px0 px0Var = yx0Var.c;
                if (px0Var != null) {
                    px0Var.invalidate();
                    break;
                }
                break;
            case 1:
                yx0Var.b0();
                break;
            case 2:
                yx0Var.B0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                px0 px0Var2 = yx0Var.c;
                if (px0Var2 != null) {
                    px0Var2.invalidate();
                    break;
                }
                break;
            case 3:
                yx0Var.b0();
                break;
            case 4:
                yx0Var.b0();
                break;
            case 5:
                yx0Var.b0();
                break;
            default:
                int intValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                yx0Var.s0(yx0Var.X.intValue(), intValue, intValue);
                break;
        }
    }
}
