// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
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
