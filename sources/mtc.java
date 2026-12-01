// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
