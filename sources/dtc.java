// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dtc implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gtc b;

    public /* synthetic */ dtc(gtc gtcVar, byte b) {
        this.a = b;
        this.b = gtcVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        gtc gtcVar = this.b;
        switch (b) {
            case 0:
                gtcVar.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gtcVar.invalidate();
                break;
            case 1:
                gtcVar.x = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                gtcVar.invalidate();
                break;
            case 2:
                gtcVar.s = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                gtcVar.invalidate();
                break;
            default:
                gtcVar.r = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                gtcVar.invalidate();
                break;
        }
    }
}
