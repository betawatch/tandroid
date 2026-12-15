// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class uzc implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ k1d b;

    public /* synthetic */ uzc(k1d k1dVar, byte b) {
        this.a = b;
        this.b = k1dVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        k1d k1dVar = this.b;
        switch (b) {
            case 0:
                k1dVar.T0(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            default:
                k1dVar.Q0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                k1dVar.c1();
                break;
        }
    }
}
