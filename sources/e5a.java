// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class e5a implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ y6a b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ e5a(y6a y6aVar, boolean z, byte b) {
        this.a = b;
        this.b = y6aVar;
        this.c = z;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        boolean z = this.c;
        y6a y6aVar = this.b;
        switch (b) {
            case 0:
                v5a v5aVar = y6aVar.i0;
                l5a l5aVar = y6aVar.j0;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (!z) {
                    floatValue = 1.0f - floatValue;
                }
                float f = 1.0f - floatValue;
                v5aVar.setAlpha(f);
                v5aVar.setTranslationY(pl.M(8.0f) * floatValue);
                l5aVar.setAlpha(floatValue);
                l5aVar.setTranslationY(pl.M(8.0f) * f);
                y6aVar.k0.setAlpha(l5aVar.getAlpha() * floatValue);
                break;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (!z) {
                    floatValue2 = 1.0f - floatValue2;
                }
                y6aVar.k0.setAlpha(y6aVar.j0.getAlpha() * floatValue2);
                break;
        }
    }
}
