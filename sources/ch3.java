// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ch3 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mh3 b;

    public /* synthetic */ ch3(mh3 mh3Var, byte b) {
        this.a = b;
        this.b = mh3Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        mh3 mh3Var = this.b;
        switch (b) {
            case 0:
                mh3Var.W3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mh3Var.invalidate();
                break;
            case 1:
                mh3Var.X3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mh3Var.invalidate();
                break;
            default:
                mh3Var.z4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mh3Var.invalidate();
                break;
        }
    }
}
