// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class huc implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ juc b;

    public /* synthetic */ huc(juc jucVar, byte b) {
        this.a = b;
        this.b = jucVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        byte b2 = 2;
        juc jucVar = this.b;
        switch (b) {
            case 0:
                jucVar.n = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                jucVar.k.invalidate();
                if (jucVar.n > 1.0f && jucVar.r == null) {
                    ValueAnimator ofInt = ValueAnimator.ofInt(pl.M(12.0f), 0);
                    jucVar.r = ofInt;
                    ofInt.addUpdateListener(new huc(jucVar, b2));
                    jucVar.r.setDuration(350 - valueAnimator.getCurrentPlayTime());
                    jucVar.r.start();
                    break;
                }
                break;
            case 1:
                jucVar.m = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                jucVar.k.invalidate();
                break;
            default:
                int intValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                if (jucVar.i <= jucVar.o / 2) {
                    intValue = -intValue;
                }
                jucVar.p = intValue;
                jucVar.k.invalidate();
                break;
        }
    }
}
