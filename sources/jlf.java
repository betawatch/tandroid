// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jlf implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ klf b;

    public /* synthetic */ jlf(klf klfVar, byte b) {
        this.a = b;
        this.b = klfVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        byte b2 = 2;
        klf klfVar = this.b;
        switch (b) {
            case 0:
                klfVar.n = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                klfVar.k.invalidate();
                if (klfVar.n > 1.0f && klfVar.r == null) {
                    ValueAnimator ofInt = ValueAnimator.ofInt(nm.M(12.0f), 0);
                    klfVar.r = ofInt;
                    ofInt.addUpdateListener(new jlf(klfVar, b2));
                    klfVar.r.setDuration(350 - valueAnimator.getCurrentPlayTime());
                    klfVar.r.start();
                    break;
                }
                break;
            case 1:
                klfVar.m = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                klfVar.k.invalidate();
                break;
            default:
                int intValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                if (klfVar.i <= klfVar.o / 2) {
                    intValue = -intValue;
                }
                klfVar.p = intValue;
                klfVar.k.invalidate();
                break;
        }
    }
}
