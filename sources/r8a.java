// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class r8a implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ maa b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ r8a(maa maaVar, boolean z, byte b) {
        this.a = b;
        this.b = maaVar;
        this.c = z;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        boolean z = this.c;
        maa maaVar = this.b;
        switch (b) {
            case 0:
                i9a i9aVar = maaVar.i0;
                y8a y8aVar = maaVar.j0;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (!z) {
                    floatValue = 1.0f - floatValue;
                }
                float f = 1.0f - floatValue;
                i9aVar.setAlpha(f);
                i9aVar.setTranslationY(bm.M(8.0f) * floatValue);
                y8aVar.setAlpha(floatValue);
                y8aVar.setTranslationY(bm.M(8.0f) * f);
                maaVar.k0.setAlpha(y8aVar.getAlpha() * floatValue);
                break;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (!z) {
                    floatValue2 = 1.0f - floatValue2;
                }
                maaVar.k0.setAlpha(maaVar.j0.getAlpha() * floatValue2);
                break;
        }
    }
}
