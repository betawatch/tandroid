// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class v3a implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ q5a b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ v3a(q5a q5aVar, boolean z, byte b) {
        this.a = b;
        this.b = q5aVar;
        this.c = z;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        boolean z = this.c;
        q5a q5aVar = this.b;
        switch (b) {
            case 0:
                n4a n4aVar = q5aVar.l0;
                d4a d4aVar = q5aVar.m0;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (!z) {
                    floatValue = 1.0f - floatValue;
                }
                float f = 1.0f - floatValue;
                n4aVar.setAlpha(f);
                n4aVar.setTranslationY(pm.M(8.0f) * floatValue);
                d4aVar.setAlpha(floatValue);
                d4aVar.setTranslationY(pm.M(8.0f) * f);
                q5aVar.n0.setAlpha(d4aVar.getAlpha() * floatValue);
                break;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (!z) {
                    floatValue2 = 1.0f - floatValue2;
                }
                q5aVar.n0.setAlpha(q5aVar.m0.getAlpha() * floatValue2);
                break;
        }
    }
}
