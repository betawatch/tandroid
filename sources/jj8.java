// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jj8 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lj8 b;

    public /* synthetic */ jj8(lj8 lj8Var, byte b) {
        this.a = b;
        this.b = lj8Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        lj8 lj8Var = this.b;
        switch (b) {
            case 0:
                lj8Var.getClass();
                lj8Var.E = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                lj8Var.invalidate();
                break;
            default:
                lj8Var.E = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                lj8Var.invalidate();
                break;
        }
    }
}
