// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jp4 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lp4 b;

    public /* synthetic */ jp4(lp4 lp4Var, byte b) {
        this.a = b;
        this.b = lp4Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        lp4 lp4Var = this.b;
        switch (b) {
            case 0:
                lp4Var.E = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                lp4Var.invalidate();
                break;
            case 1:
                lp4Var.getClass();
                lp4Var.w = Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                lp4Var.invalidate();
                break;
            default:
                lp4Var.n = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                lp4Var.invalidate();
                break;
        }
    }
}
