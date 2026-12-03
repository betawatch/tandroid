// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class c7c implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e7c b;

    public /* synthetic */ c7c(e7c e7cVar, byte b) {
        this.a = b;
        this.b = e7cVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        e7c e7cVar = this.b;
        switch (b) {
            case 0:
                po4 po4Var = e7cVar.f;
                po4Var.setScaleX(Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue()));
                po4Var.setScaleY(Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue()));
                po4Var.invalidate();
                break;
            default:
                e7cVar.G = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                e7cVar.h();
                break;
        }
    }
}
