// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class msc implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nsc b;

    public /* synthetic */ msc(nsc nscVar, byte b) {
        this.a = b;
        this.b = nscVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        nsc nscVar = this.b;
        switch (b) {
            case 0:
                nscVar.getClass();
                nscVar.R = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nscVar.a(nscVar.S, nscVar.T);
                break;
            default:
                nscVar.a0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nscVar.invalidate();
                break;
        }
    }
}
