// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dzb implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ezb b;

    public /* synthetic */ dzb(ezb ezbVar, byte b) {
        this.a = b;
        this.b = ezbVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ezb ezbVar = this.b;
        switch (b) {
            case 0:
                ezbVar.G = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ezbVar.invalidate();
                break;
            case 1:
                ezbVar.G = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ezbVar.invalidate();
                break;
            case 2:
                ezbVar.f = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ezbVar.invalidate();
                break;
            case 3:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ezbVar.s = floatValue;
                ezbVar.x = (int) ((ezbVar.h * floatValue) + 0.0f);
                ezbVar.invalidate();
                break;
            default:
                ezbVar.w = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ezbVar.y = ezbVar.r + ((int) Math.ceil((ezbVar.n - r0) * r4));
                ezbVar.invalidate();
                break;
        }
    }
}
