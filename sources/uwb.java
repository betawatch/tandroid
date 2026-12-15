// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class uwb implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vwb b;

    public /* synthetic */ uwb(vwb vwbVar, byte b) {
        this.a = b;
        this.b = vwbVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        vwb vwbVar = this.b;
        switch (b) {
            case 0:
                vwbVar.G = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vwbVar.invalidate();
                break;
            case 1:
                vwbVar.G = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vwbVar.invalidate();
                break;
            case 2:
                vwbVar.f = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vwbVar.invalidate();
                break;
            case 3:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vwbVar.s = floatValue;
                vwbVar.x = (int) ((vwbVar.h * floatValue) + 0.0f);
                vwbVar.invalidate();
                break;
            default:
                vwbVar.w = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vwbVar.y = vwbVar.r + ((int) Math.ceil((vwbVar.n - r0) * r4));
                vwbVar.invalidate();
                break;
        }
    }
}
