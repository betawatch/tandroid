// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kuc implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ luc b;

    public /* synthetic */ kuc(luc lucVar, byte b) {
        this.a = b;
        this.b = lucVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        luc lucVar = this.b;
        switch (b) {
            case 0:
                int intValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                lucVar.d = intValue;
                lucVar.e = intValue;
                lucVar.f = intValue;
                lucVar.h = intValue;
                lucVar.n = intValue;
                lucVar.invalidate();
                break;
            default:
                lucVar.getClass();
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                lucVar.d = pl.W1(floatValue, lucVar.G, pl.M(56.0f));
                lucVar.e = pl.W1(floatValue, lucVar.G, pl.M(36.0f));
                lucVar.f = pl.W1(floatValue, lucVar.G, pl.M(60.0f));
                lucVar.h = pl.W1(floatValue, lucVar.G, pl.M(36.0f));
                lucVar.n = pl.W1(floatValue, lucVar.G, pl.M(64.0f));
                lucVar.r = pl.W1(floatValue, 0, pl.M(50.0f));
                lucVar.s = pl.W1(floatValue, 0, pl.M(20.0f));
                lucVar.w = pl.W1(floatValue, 0, 0);
                lucVar.x = pl.W1(floatValue, 0, pl.M(-20.0f));
                lucVar.y = pl.W1(floatValue, 0, pl.M(-40.0f));
                lucVar.invalidate();
                break;
        }
    }
}
