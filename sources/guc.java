// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class guc implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ iuc b;

    public /* synthetic */ guc(iuc iucVar, byte b) {
        this.a = b;
        this.b = iucVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        byte b2 = 2;
        iuc iucVar = this.b;
        switch (b) {
            case 0:
                iucVar.n = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                iucVar.k.invalidate();
                if (iucVar.n > 1.0f && iucVar.r == null) {
                    ValueAnimator ofInt = ValueAnimator.ofInt(ol.M(12.0f), 0);
                    iucVar.r = ofInt;
                    ofInt.addUpdateListener(new guc(iucVar, b2));
                    iucVar.r.setDuration(350 - valueAnimator.getCurrentPlayTime());
                    iucVar.r.start();
                    break;
                }
                break;
            case 1:
                iucVar.m = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                iucVar.k.invalidate();
                break;
            default:
                int intValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                if (iucVar.i <= iucVar.o / 2) {
                    intValue = -intValue;
                }
                iucVar.p = intValue;
                iucVar.k.invalidate();
                break;
        }
    }
}
