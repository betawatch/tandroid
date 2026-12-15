// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cxc implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fxc b;

    public /* synthetic */ cxc(fxc fxcVar, byte b) {
        this.a = b;
        this.b = fxcVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        fxc fxcVar = this.b;
        switch (b) {
            case 0:
                fxcVar.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                fxcVar.invalidate();
                break;
            case 1:
                fxcVar.x = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                fxcVar.invalidate();
                break;
            case 2:
                fxcVar.s = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                fxcVar.invalidate();
                break;
            default:
                fxcVar.r = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                fxcVar.invalidate();
                break;
        }
    }
}
