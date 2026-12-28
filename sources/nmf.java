// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final /* synthetic */ class nmf implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cof b;

    public /* synthetic */ nmf(cof cofVar, byte b) {
        this.a = b;
        this.b = cofVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        cof cofVar = this.b;
        switch (b) {
            case 0:
                cofVar.c1(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            default:
                cofVar.T0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                cofVar.m1();
                break;
        }
    }
}
