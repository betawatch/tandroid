// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ez0 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lz0 b;

    public /* synthetic */ ez0(lz0 lz0Var, byte b) {
        this.a = b;
        this.b = lz0Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        lz0 lz0Var = this.b;
        switch (b) {
            case 0:
                lz0Var.W = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                lz0Var.invalidate();
                break;
            case 1:
                lz0Var.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                break;
            default:
                lz0Var.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                lz0Var.invalidate();
                break;
        }
    }
}
