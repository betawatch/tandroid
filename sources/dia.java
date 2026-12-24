// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dia implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xja b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ dia(xja xjaVar, boolean z, byte b) {
        this.a = b;
        this.b = xjaVar;
        this.c = z;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        boolean z = this.c;
        xja xjaVar = this.b;
        switch (b) {
            case 0:
                via viaVar = xjaVar.l0;
                kia kiaVar = xjaVar.m0;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (!z) {
                    floatValue = 1.0f - floatValue;
                }
                float f = 1.0f - floatValue;
                viaVar.setAlpha(f);
                viaVar.setTranslationY(cn.M(8.0f) * floatValue);
                kiaVar.setAlpha(floatValue);
                kiaVar.setTranslationY(cn.M(8.0f) * f);
                xjaVar.n0.setAlpha(kiaVar.getAlpha() * floatValue);
                break;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (!z) {
                    floatValue2 = 1.0f - floatValue2;
                }
                xjaVar.n0.setAlpha(xjaVar.m0.getAlpha() * floatValue2);
                break;
        }
    }
}
