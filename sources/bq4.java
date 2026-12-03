// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bq4 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dq4 b;

    public /* synthetic */ bq4(dq4 dq4Var, byte b) {
        this.a = b;
        this.b = dq4Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        dq4 dq4Var = this.b;
        switch (b) {
            case 0:
                dq4Var.E = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                dq4Var.invalidate();
                break;
            case 1:
                dq4Var.getClass();
                dq4Var.w = Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                dq4Var.invalidate();
                break;
            default:
                dq4Var.n = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                dq4Var.invalidate();
                break;
        }
    }
}
