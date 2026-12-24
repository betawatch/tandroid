// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jn3 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ln3 b;

    public /* synthetic */ jn3(ln3 ln3Var, byte b) {
        this.a = b;
        this.b = ln3Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ln3 ln3Var = this.b;
        switch (b) {
            case 0:
                ln3Var.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ln3Var.requestLayout();
                dw2 dw2Var = ln3Var.c;
                if (dw2Var != null) {
                    dw2Var.accept(Float.valueOf(ln3Var.a));
                    break;
                }
                break;
            default:
                ln3Var.getClass();
                ln3Var.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ln3Var.requestLayout();
                dw2 dw2Var2 = ln3Var.c;
                if (dw2Var2 != null) {
                    dw2Var2.accept(Float.valueOf(ln3Var.a));
                    break;
                }
                break;
        }
    }
}
