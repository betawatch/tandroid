// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qbc implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sbc b;

    public /* synthetic */ qbc(sbc sbcVar, byte b) {
        this.a = b;
        this.b = sbcVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        sbc sbcVar = this.b;
        switch (b) {
            case 0:
                sbcVar.V = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                sbcVar.h();
                sbcVar.g();
                break;
            default:
                sbcVar.M = Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                sbcVar.h.invalidate();
                break;
        }
    }
}
