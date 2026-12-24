// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kad implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nad b;

    public /* synthetic */ kad(nad nadVar, byte b) {
        this.a = b;
        this.b = nadVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        nad nadVar = this.b;
        switch (b) {
            case 0:
                nadVar.K = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nadVar.invalidate();
                break;
            case 1:
                nadVar.x = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                nadVar.invalidate();
                break;
            case 2:
                nadVar.s = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                nadVar.invalidate();
                break;
            default:
                nadVar.r = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                nadVar.invalidate();
                break;
        }
    }
}
