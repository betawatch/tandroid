// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class uwc implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vwc b;

    public /* synthetic */ uwc(vwc vwcVar, byte b) {
        this.a = b;
        this.b = vwcVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        vwc vwcVar = this.b;
        switch (b) {
            case 0:
                int intValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                vwcVar.d = intValue;
                vwcVar.e = intValue;
                vwcVar.f = intValue;
                vwcVar.h = intValue;
                vwcVar.n = intValue;
                vwcVar.invalidate();
                break;
            default:
                vwcVar.getClass();
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vwcVar.d = bm.X1(floatValue, vwcVar.G, bm.M(56.0f));
                vwcVar.e = bm.X1(floatValue, vwcVar.G, bm.M(36.0f));
                vwcVar.f = bm.X1(floatValue, vwcVar.G, bm.M(60.0f));
                vwcVar.h = bm.X1(floatValue, vwcVar.G, bm.M(36.0f));
                vwcVar.n = bm.X1(floatValue, vwcVar.G, bm.M(64.0f));
                vwcVar.r = bm.X1(floatValue, 0, bm.M(50.0f));
                vwcVar.s = bm.X1(floatValue, 0, bm.M(20.0f));
                vwcVar.w = bm.X1(floatValue, 0, 0);
                vwcVar.x = bm.X1(floatValue, 0, bm.M(-20.0f));
                vwcVar.y = bm.X1(floatValue, 0, bm.M(-40.0f));
                vwcVar.invalidate();
                break;
        }
    }
}
