// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class m6a implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ g8a b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ m6a(g8a g8aVar, boolean z, byte b) {
        this.a = b;
        this.b = g8aVar;
        this.c = z;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        boolean z = this.c;
        g8a g8aVar = this.b;
        switch (b) {
            case 0:
                d7a d7aVar = g8aVar.i0;
                t6a t6aVar = g8aVar.j0;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (!z) {
                    floatValue = 1.0f - floatValue;
                }
                float f = 1.0f - floatValue;
                d7aVar.setAlpha(f);
                d7aVar.setTranslationY(pl.M(8.0f) * floatValue);
                t6aVar.setAlpha(floatValue);
                t6aVar.setTranslationY(pl.M(8.0f) * f);
                g8aVar.k0.setAlpha(t6aVar.getAlpha() * floatValue);
                break;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (!z) {
                    floatValue2 = 1.0f - floatValue2;
                }
                g8aVar.k0.setAlpha(g8aVar.j0.getAlpha() * floatValue2);
                break;
        }
    }
}
