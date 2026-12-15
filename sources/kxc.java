// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kxc implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nxc b;

    public /* synthetic */ kxc(nxc nxcVar, byte b) {
        this.a = b;
        this.b = nxcVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        nxc nxcVar = this.b;
        switch (b) {
            case 0:
                nxcVar.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nxcVar.invalidate();
                break;
            case 1:
                nxcVar.x = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                nxcVar.invalidate();
                break;
            case 2:
                nxcVar.s = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                nxcVar.invalidate();
                break;
            default:
                nxcVar.r = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                nxcVar.invalidate();
                break;
        }
    }
}
