// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tn8 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wn8 b;

    public /* synthetic */ tn8(wn8 wn8Var, byte b) {
        this.a = b;
        this.b = wn8Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        wn8 wn8Var = this.b;
        switch (b) {
            case 0:
                wn8Var.b = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wn8Var.c(true);
                break;
            default:
                wn8Var.getClass();
                wn8Var.F = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wn8Var.c(true);
                break;
        }
    }
}
