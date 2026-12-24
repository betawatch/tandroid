// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qt8 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tt8 b;

    public /* synthetic */ qt8(tt8 tt8Var, byte b) {
        this.a = b;
        this.b = tt8Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        tt8 tt8Var = this.b;
        switch (b) {
            case 0:
                tt8Var.b = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                tt8Var.c(true);
                break;
            default:
                tt8Var.getClass();
                tt8Var.F = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                tt8Var.c(true);
                break;
        }
    }
}
