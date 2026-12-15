// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class lqa implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lra b;
    public final /* synthetic */ rsa c;

    public /* synthetic */ lqa(rsa rsaVar, lra lraVar, byte b) {
        this.a = b;
        this.c = rsaVar;
        this.b = lraVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        lra lraVar = this.b;
        rsa rsaVar = this.c;
        switch (b) {
            case 0:
                rsaVar.q1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                lraVar.h.invalidate();
                break;
            default:
                rsaVar.q1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                lraVar.h.invalidate();
                break;
        }
    }
}
