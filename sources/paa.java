// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class paa implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jca b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ paa(jca jcaVar, boolean z, byte b) {
        this.a = b;
        this.b = jcaVar;
        this.c = z;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        boolean z = this.c;
        jca jcaVar = this.b;
        switch (b) {
            case 0:
                gba gbaVar = jcaVar.i0;
                waa waaVar = jcaVar.j0;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (!z) {
                    floatValue = 1.0f - floatValue;
                }
                float f = 1.0f - floatValue;
                gbaVar.setAlpha(f);
                gbaVar.setTranslationY(bm.M(8.0f) * floatValue);
                waaVar.setAlpha(floatValue);
                waaVar.setTranslationY(bm.M(8.0f) * f);
                jcaVar.k0.setAlpha(waaVar.getAlpha() * floatValue);
                break;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (!z) {
                    floatValue2 = 1.0f - floatValue2;
                }
                jcaVar.k0.setAlpha(jcaVar.j0.getAlpha() * floatValue2);
                break;
        }
    }
}
