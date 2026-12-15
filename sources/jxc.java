// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jxc implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lxc b;

    public /* synthetic */ jxc(lxc lxcVar, byte b) {
        this.a = b;
        this.b = lxcVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        lxc lxcVar = this.b;
        switch (b) {
            case 0:
                lxcVar.getClass();
                lxcVar.I = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                lxcVar.invalidate();
                lxcVar.U.c();
                break;
            case 1:
                lxcVar.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                lxcVar.invalidate();
                lxcVar.U.c();
                break;
            case 2:
                lxcVar.getClass();
                lxcVar.I = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                lxcVar.invalidate();
                lxcVar.U.c();
                break;
            case 3:
                lxcVar.F = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                lxcVar.invalidate();
                break;
            case 4:
                lxcVar.G = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                lxcVar.invalidate();
                break;
            default:
                lxcVar.F = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                lxcVar.invalidate();
                break;
        }
    }
}
