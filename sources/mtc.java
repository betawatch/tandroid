// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mtc implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ otc b;

    public /* synthetic */ mtc(otc otcVar, byte b) {
        this.a = b;
        this.b = otcVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        byte b2 = 2;
        otc otcVar = this.b;
        switch (b) {
            case 0:
                otcVar.n = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                otcVar.k.invalidate();
                if (otcVar.n > 1.0f && otcVar.r == null) {
                    ValueAnimator ofInt = ValueAnimator.ofInt(gl.M(12.0f), 0);
                    otcVar.r = ofInt;
                    ofInt.addUpdateListener(new mtc(otcVar, b2));
                    otcVar.r.setDuration(350 - valueAnimator.getCurrentPlayTime());
                    otcVar.r.start();
                    break;
                }
                break;
            case 1:
                otcVar.m = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                otcVar.k.invalidate();
                break;
            default:
                int intValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                if (otcVar.i <= otcVar.o / 2) {
                    intValue = -intValue;
                }
                otcVar.p = intValue;
                otcVar.k.invalidate();
                break;
        }
    }
}
