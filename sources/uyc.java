// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class uyc implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wyc b;

    public /* synthetic */ uyc(wyc wycVar, byte b) {
        this.a = b;
        this.b = wycVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        byte b2 = 2;
        wyc wycVar = this.b;
        switch (b) {
            case 0:
                wycVar.n = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wycVar.k.invalidate();
                if (wycVar.n > 1.0f && wycVar.r == null) {
                    ValueAnimator ofInt = ValueAnimator.ofInt(bm.M(12.0f), 0);
                    wycVar.r = ofInt;
                    ofInt.addUpdateListener(new uyc(wycVar, b2));
                    wycVar.r.setDuration(350 - valueAnimator.getCurrentPlayTime());
                    wycVar.r.start();
                    break;
                }
                break;
            case 1:
                wycVar.m = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                wycVar.k.invalidate();
                break;
            default:
                int intValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                if (wycVar.i <= wycVar.o / 2) {
                    intValue = -intValue;
                }
                wycVar.p = intValue;
                wycVar.k.invalidate();
                break;
        }
    }
}
