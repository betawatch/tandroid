// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nxc implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qxc b;

    public /* synthetic */ nxc(qxc qxcVar, byte b) {
        this.a = b;
        this.b = qxcVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        qxc qxcVar = this.b;
        switch (b) {
            case 0:
                qxcVar.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qxcVar.invalidate();
                break;
            case 1:
                qxcVar.x = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                qxcVar.invalidate();
                break;
            case 2:
                qxcVar.s = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                qxcVar.invalidate();
                break;
            default:
                qxcVar.r = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                qxcVar.invalidate();
                break;
        }
    }
}
