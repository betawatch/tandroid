// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class dha implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xia b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ dha(xia xiaVar, boolean z, byte b) {
        this.a = b;
        this.b = xiaVar;
        this.c = z;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        boolean z = this.c;
        xia xiaVar = this.b;
        switch (b) {
            case 0:
                uha uhaVar = xiaVar.l0;
                kha khaVar = xiaVar.m0;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (!z) {
                    floatValue = 1.0f - floatValue;
                }
                float f = 1.0f - floatValue;
                uhaVar.setAlpha(f);
                uhaVar.setTranslationY(cn.M(8.0f) * floatValue);
                khaVar.setAlpha(floatValue);
                khaVar.setTranslationY(cn.M(8.0f) * f);
                xiaVar.n0.setAlpha(khaVar.getAlpha() * floatValue);
                break;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (!z) {
                    floatValue2 = 1.0f - floatValue2;
                }
                xiaVar.n0.setAlpha(xiaVar.m0.getAlpha() * floatValue2);
                break;
        }
    }
}
