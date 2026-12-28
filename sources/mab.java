// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mab implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pab b;

    public /* synthetic */ mab(pab pabVar, byte b) {
        this.a = b;
        this.b = pabVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        pab pabVar = this.b;
        switch (b) {
            case 0:
                pabVar.I = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                pabVar.invalidate();
                break;
            case 1:
                pabVar.m(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            default:
                pabVar.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                pabVar.invalidate();
                break;
        }
    }
}
