// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ivc implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xwc b;

    public /* synthetic */ ivc(xwc xwcVar, byte b) {
        this.a = b;
        this.b = xwcVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        xwc xwcVar = this.b;
        switch (b) {
            case 0:
                xwcVar.S0(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            default:
                xwcVar.Q0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xwcVar.b1();
                break;
        }
    }
}
