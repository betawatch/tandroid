// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class syc implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uyc b;

    public /* synthetic */ syc(uyc uycVar, byte b) {
        this.a = b;
        this.b = uycVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        byte b2 = 2;
        uyc uycVar = this.b;
        switch (b) {
            case 0:
                uycVar.n = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                uycVar.k.invalidate();
                if (uycVar.n > 1.0f && uycVar.r == null) {
                    ValueAnimator ofInt = ValueAnimator.ofInt(bm.M(12.0f), 0);
                    uycVar.r = ofInt;
                    ofInt.addUpdateListener(new syc(uycVar, b2));
                    uycVar.r.setDuration(350 - valueAnimator.getCurrentPlayTime());
                    uycVar.r.start();
                    break;
                }
                break;
            case 1:
                uycVar.m = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                uycVar.k.invalidate();
                break;
            default:
                int intValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                if (uycVar.i <= uycVar.o / 2) {
                    intValue = -intValue;
                }
                uycVar.p = intValue;
                uycVar.k.invalidate();
                break;
        }
    }
}
