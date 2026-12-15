// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class u8a implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ paa b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ u8a(paa paaVar, boolean z, byte b) {
        this.a = b;
        this.b = paaVar;
        this.c = z;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        boolean z = this.c;
        paa paaVar = this.b;
        switch (b) {
            case 0:
                l9a l9aVar = paaVar.i0;
                b9a b9aVar = paaVar.j0;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (!z) {
                    floatValue = 1.0f - floatValue;
                }
                float f = 1.0f - floatValue;
                l9aVar.setAlpha(f);
                l9aVar.setTranslationY(bm.M(8.0f) * floatValue);
                b9aVar.setAlpha(floatValue);
                b9aVar.setTranslationY(bm.M(8.0f) * f);
                paaVar.k0.setAlpha(b9aVar.getAlpha() * floatValue);
                break;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (!z) {
                    floatValue2 = 1.0f - floatValue2;
                }
                paaVar.k0.setAlpha(paaVar.j0.getAlpha() * floatValue2);
                break;
        }
    }
}
