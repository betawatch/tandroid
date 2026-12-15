// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fxc implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gxc b;

    public /* synthetic */ fxc(gxc gxcVar, byte b) {
        this.a = b;
        this.b = gxcVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        gxc gxcVar = this.b;
        switch (b) {
            case 0:
                int intValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                gxcVar.d = intValue;
                gxcVar.e = intValue;
                gxcVar.f = intValue;
                gxcVar.h = intValue;
                gxcVar.n = intValue;
                gxcVar.invalidate();
                break;
            default:
                gxcVar.getClass();
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gxcVar.d = bm.X1(floatValue, gxcVar.G, bm.M(56.0f));
                gxcVar.e = bm.X1(floatValue, gxcVar.G, bm.M(36.0f));
                gxcVar.f = bm.X1(floatValue, gxcVar.G, bm.M(60.0f));
                gxcVar.h = bm.X1(floatValue, gxcVar.G, bm.M(36.0f));
                gxcVar.n = bm.X1(floatValue, gxcVar.G, bm.M(64.0f));
                gxcVar.r = bm.X1(floatValue, 0, bm.M(50.0f));
                gxcVar.s = bm.X1(floatValue, 0, bm.M(20.0f));
                gxcVar.w = bm.X1(floatValue, 0, 0);
                gxcVar.x = bm.X1(floatValue, 0, bm.M(-20.0f));
                gxcVar.y = bm.X1(floatValue, 0, bm.M(-40.0f));
                gxcVar.invalidate();
                break;
        }
    }
}
