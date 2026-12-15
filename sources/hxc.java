// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hxc implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ixc b;

    public /* synthetic */ hxc(ixc ixcVar, byte b) {
        this.a = b;
        this.b = ixcVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ixc ixcVar = this.b;
        switch (b) {
            case 0:
                int intValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                ixcVar.d = intValue;
                ixcVar.e = intValue;
                ixcVar.f = intValue;
                ixcVar.h = intValue;
                ixcVar.n = intValue;
                ixcVar.invalidate();
                break;
            default:
                ixcVar.getClass();
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ixcVar.d = bm.X1(floatValue, ixcVar.G, bm.M(56.0f));
                ixcVar.e = bm.X1(floatValue, ixcVar.G, bm.M(36.0f));
                ixcVar.f = bm.X1(floatValue, ixcVar.G, bm.M(60.0f));
                ixcVar.h = bm.X1(floatValue, ixcVar.G, bm.M(36.0f));
                ixcVar.n = bm.X1(floatValue, ixcVar.G, bm.M(64.0f));
                ixcVar.r = bm.X1(floatValue, 0, bm.M(50.0f));
                ixcVar.s = bm.X1(floatValue, 0, bm.M(20.0f));
                ixcVar.w = bm.X1(floatValue, 0, 0);
                ixcVar.x = bm.X1(floatValue, 0, bm.M(-20.0f));
                ixcVar.y = bm.X1(floatValue, 0, bm.M(-40.0f));
                ixcVar.invalidate();
                break;
        }
    }
}
