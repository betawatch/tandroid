// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class exc implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gxc b;

    public /* synthetic */ exc(gxc gxcVar, byte b) {
        this.a = b;
        this.b = gxcVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        gxc gxcVar = this.b;
        switch (b) {
            case 0:
                gxcVar.getClass();
                gxcVar.I = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                gxcVar.invalidate();
                gxcVar.U.c();
                break;
            case 1:
                gxcVar.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gxcVar.invalidate();
                gxcVar.U.c();
                break;
            case 2:
                gxcVar.getClass();
                gxcVar.I = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                gxcVar.invalidate();
                gxcVar.U.c();
                break;
            case 3:
                gxcVar.F = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                gxcVar.invalidate();
                break;
            case 4:
                gxcVar.G = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                gxcVar.invalidate();
                break;
            default:
                gxcVar.F = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                gxcVar.invalidate();
                break;
        }
    }
}
