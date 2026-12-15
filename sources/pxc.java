// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pxc implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sxc b;

    public /* synthetic */ pxc(sxc sxcVar, byte b) {
        this.a = b;
        this.b = sxcVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        sxc sxcVar = this.b;
        switch (b) {
            case 0:
                sxcVar.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                sxcVar.invalidate();
                break;
            case 1:
                sxcVar.x = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                sxcVar.invalidate();
                break;
            case 2:
                sxcVar.s = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                sxcVar.invalidate();
                break;
            default:
                sxcVar.r = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                sxcVar.invalidate();
                break;
        }
    }
}
