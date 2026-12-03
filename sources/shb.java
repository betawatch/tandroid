// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes3.dex */
public final /* synthetic */ class shb implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vhb b;

    public /* synthetic */ shb(vhb vhbVar, byte b) {
        this.a = b;
        this.b = vhbVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        vhb vhbVar = this.b;
        switch (b) {
            case 0:
                hib hibVar = vhbVar.C0;
                hibVar.Y = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hibVar.V();
                break;
            default:
                hib hibVar2 = vhbVar.C0;
                hibVar2.X = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hibVar2.V();
                break;
        }
    }
}
