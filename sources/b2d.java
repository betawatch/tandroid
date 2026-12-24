// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class b2d implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d2d b;

    public /* synthetic */ b2d(d2d d2dVar, byte b) {
        this.a = b;
        this.b = d2dVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        byte b2 = 2;
        d2d d2dVar = this.b;
        switch (b) {
            case 0:
                d2dVar.n = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                d2dVar.k.invalidate();
                if (d2dVar.n > 1.0f && d2dVar.r == null) {
                    ValueAnimator ofInt = ValueAnimator.ofInt(bm.M(12.0f), 0);
                    d2dVar.r = ofInt;
                    ofInt.addUpdateListener(new b2d(d2dVar, b2));
                    d2dVar.r.setDuration(350 - valueAnimator.getCurrentPlayTime());
                    d2dVar.r.start();
                    break;
                }
                break;
            case 1:
                d2dVar.m = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                d2dVar.k.invalidate();
                break;
            default:
                int intValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                if (d2dVar.i <= d2dVar.o / 2) {
                    intValue = -intValue;
                }
                d2dVar.p = intValue;
                d2dVar.k.invalidate();
                break;
        }
    }
}
