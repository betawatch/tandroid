// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dqc implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gqc b;

    public /* synthetic */ dqc(gqc gqcVar, byte b) {
        this.a = b;
        this.b = gqcVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        gqc gqcVar = this.b;
        switch (b) {
            case 0:
                gqcVar.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gqcVar.invalidate();
                break;
            case 1:
                gqcVar.x = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                gqcVar.invalidate();
                break;
            case 2:
                gqcVar.s = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                gqcVar.invalidate();
                break;
            default:
                gqcVar.r = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                gqcVar.invalidate();
                break;
        }
    }
}
