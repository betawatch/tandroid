// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qyc implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ syc b;

    public /* synthetic */ qyc(syc sycVar, byte b) {
        this.a = b;
        this.b = sycVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        byte b2 = 2;
        syc sycVar = this.b;
        switch (b) {
            case 0:
                sycVar.n = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                sycVar.k.invalidate();
                if (sycVar.n > 1.0f && sycVar.r == null) {
                    ValueAnimator ofInt = ValueAnimator.ofInt(bm.M(12.0f), 0);
                    sycVar.r = ofInt;
                    ofInt.addUpdateListener(new qyc(sycVar, b2));
                    sycVar.r.setDuration(350 - valueAnimator.getCurrentPlayTime());
                    sycVar.r.start();
                    break;
                }
                break;
            case 1:
                sycVar.m = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                sycVar.k.invalidate();
                break;
            default:
                int intValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                if (sycVar.i <= sycVar.o / 2) {
                    intValue = -intValue;
                }
                sycVar.p = intValue;
                sycVar.k.invalidate();
                break;
        }
    }
}
