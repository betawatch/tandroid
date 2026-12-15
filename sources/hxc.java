// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hxc implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jxc b;

    public /* synthetic */ hxc(jxc jxcVar, byte b) {
        this.a = b;
        this.b = jxcVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        jxc jxcVar = this.b;
        switch (b) {
            case 0:
                jxcVar.getClass();
                jxcVar.I = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                jxcVar.invalidate();
                jxcVar.U.c();
                break;
            case 1:
                jxcVar.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                jxcVar.invalidate();
                jxcVar.U.c();
                break;
            case 2:
                jxcVar.getClass();
                jxcVar.I = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                jxcVar.invalidate();
                jxcVar.U.c();
                break;
            case 3:
                jxcVar.F = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                jxcVar.invalidate();
                break;
            case 4:
                jxcVar.G = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                jxcVar.invalidate();
                break;
            default:
                jxcVar.F = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                jxcVar.invalidate();
                break;
        }
    }
}
