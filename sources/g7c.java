// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class g7c implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ i7c b;

    public /* synthetic */ g7c(i7c i7cVar, byte b) {
        this.a = b;
        this.b = i7cVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        i7c i7cVar = this.b;
        switch (b) {
            case 0:
                i7cVar.V = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                i7cVar.h();
                i7cVar.g();
                break;
            default:
                i7cVar.M = Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                i7cVar.h.invalidate();
                break;
        }
    }
}
