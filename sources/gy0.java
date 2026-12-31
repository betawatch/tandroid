// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class gy0 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sy0 b;

    public /* synthetic */ gy0(sy0 sy0Var, byte b) {
        this.a = b;
        this.b = sy0Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        sy0 sy0Var = this.b;
        switch (b) {
            case 0:
                sy0Var.E0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                jy0 jy0Var = sy0Var.c;
                if (jy0Var != null) {
                    jy0Var.invalidate();
                    break;
                }
                break;
            case 1:
                sy0Var.b0();
                break;
            case 2:
                sy0Var.E0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                jy0 jy0Var2 = sy0Var.c;
                if (jy0Var2 != null) {
                    jy0Var2.invalidate();
                    break;
                }
                break;
            case 3:
                sy0Var.b0();
                break;
            case 4:
                sy0Var.b0();
                break;
            case 5:
                sy0Var.b0();
                break;
            default:
                int intValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                sy0Var.s0(sy0Var.a0.intValue(), intValue, intValue);
                break;
        }
    }
}
