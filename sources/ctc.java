// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ctc implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ftc b;

    public /* synthetic */ ctc(ftc ftcVar, byte b) {
        this.a = b;
        this.b = ftcVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ftc ftcVar = this.b;
        switch (b) {
            case 0:
                ftcVar.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ftcVar.invalidate();
                break;
            case 1:
                ftcVar.x = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                ftcVar.invalidate();
                break;
            case 2:
                ftcVar.s = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                ftcVar.invalidate();
                break;
            default:
                ftcVar.r = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                ftcVar.invalidate();
                break;
        }
    }
}
