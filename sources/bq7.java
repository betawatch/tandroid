// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bq7 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wq7 b;

    public /* synthetic */ bq7(wq7 wq7Var, byte b) {
        this.a = b;
        this.b = wq7Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        wq7 wq7Var = this.b;
        switch (b) {
            case 0:
                wq7Var.F = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wq7Var.x1();
                break;
            default:
                wq7Var.Q0();
                break;
        }
    }
}
