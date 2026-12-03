// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final /* synthetic */ class tcb implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ adb b;
    public final /* synthetic */ float c;
    public final /* synthetic */ float d;

    public /* synthetic */ tcb(adb adbVar, float f, float f2, byte b) {
        this.a = b;
        this.b = adbVar;
        this.c = f;
        this.d = f2;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        float f = this.d;
        float f2 = this.c;
        adb adbVar = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                adbVar.setScrollY((int) ol.S1(f2, 0.0f, floatValue));
                zcb zcbVar = adbVar.b0;
                zcbVar.x = ol.S1(f, 0.0f, floatValue);
                zcbVar.invalidate();
                break;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                adbVar.setScrollY((int) ol.S1(f2, Math.min((adbVar.getMeasuredHeight() - adbVar.u0) - ol.M(64.0f), adbVar.r0.getBottom() - adbVar.getMeasuredHeight()), floatValue2));
                zcb zcbVar2 = adbVar.b0;
                zcbVar2.x = ol.S1(f, 1.0f, floatValue2);
                zcbVar2.invalidate();
                break;
        }
    }
}
