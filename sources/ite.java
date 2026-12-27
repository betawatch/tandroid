// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ite implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kte b;

    public /* synthetic */ ite(kte kteVar, byte b) {
        this.a = b;
        this.b = kteVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        byte b2 = 2;
        kte kteVar = this.b;
        switch (b) {
            case 0:
                kteVar.n = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                kteVar.k.invalidate();
                if (kteVar.n > 1.0f && kteVar.r == null) {
                    ValueAnimator ofInt = ValueAnimator.ofInt(an.M(12.0f), 0);
                    kteVar.r = ofInt;
                    ofInt.addUpdateListener(new ite(kteVar, b2));
                    kteVar.r.setDuration(350 - valueAnimator.getCurrentPlayTime());
                    kteVar.r.start();
                    break;
                }
                break;
            case 1:
                kteVar.m = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                kteVar.k.invalidate();
                break;
            default:
                int intValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                if (kteVar.i <= kteVar.o / 2) {
                    intValue = -intValue;
                }
                kteVar.p = intValue;
                kteVar.k.invalidate();
                break;
        }
    }
}
