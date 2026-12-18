// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class oga implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ iia b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ oga(iia iiaVar, boolean z, byte b) {
        this.a = b;
        this.b = iiaVar;
        this.c = z;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        boolean z = this.c;
        iia iiaVar = this.b;
        switch (b) {
            case 0:
                fha fhaVar = iiaVar.l0;
                vga vgaVar = iiaVar.m0;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (!z) {
                    floatValue = 1.0f - floatValue;
                }
                float f = 1.0f - floatValue;
                fhaVar.setAlpha(f);
                fhaVar.setTranslationY(cm.M(8.0f) * floatValue);
                vgaVar.setAlpha(floatValue);
                vgaVar.setTranslationY(cm.M(8.0f) * f);
                iiaVar.n0.setAlpha(vgaVar.getAlpha() * floatValue);
                break;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (!z) {
                    floatValue2 = 1.0f - floatValue2;
                }
                iiaVar.n0.setAlpha(iiaVar.m0.getAlpha() * floatValue2);
                break;
        }
    }
}
