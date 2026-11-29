// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hrc implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jrc b;

    public /* synthetic */ hrc(jrc jrcVar, byte b) {
        this.a = b;
        this.b = jrcVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        byte b2 = 2;
        jrc jrcVar = this.b;
        switch (b) {
            case 0:
                jrcVar.n = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                jrcVar.k.invalidate();
                if (jrcVar.n > 1.0f && jrcVar.r == null) {
                    ValueAnimator ofInt = ValueAnimator.ofInt(hm.L(12.0f), 0);
                    jrcVar.r = ofInt;
                    ofInt.addUpdateListener(new hrc(jrcVar, b2));
                    jrcVar.r.setDuration(350 - valueAnimator.getCurrentPlayTime());
                    jrcVar.r.start();
                    break;
                }
                break;
            case 1:
                jrcVar.m = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                jrcVar.k.invalidate();
                break;
            default:
                int intValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                if (jrcVar.i <= jrcVar.o / 2) {
                    intValue = -intValue;
                }
                jrcVar.p = intValue;
                jrcVar.k.invalidate();
                break;
        }
    }
}
