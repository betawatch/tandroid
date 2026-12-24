// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class o0d implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p0d b;

    public /* synthetic */ o0d(p0d p0dVar, byte b) {
        this.a = b;
        this.b = p0dVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        p0d p0dVar = this.b;
        switch (b) {
            case 0:
                int intValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                p0dVar.d = intValue;
                p0dVar.e = intValue;
                p0dVar.f = intValue;
                p0dVar.h = intValue;
                p0dVar.n = intValue;
                p0dVar.invalidate();
                break;
            default:
                p0dVar.getClass();
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                p0dVar.d = bm.Y1(floatValue, p0dVar.G, bm.M(56.0f));
                p0dVar.e = bm.Y1(floatValue, p0dVar.G, bm.M(36.0f));
                p0dVar.f = bm.Y1(floatValue, p0dVar.G, bm.M(60.0f));
                p0dVar.h = bm.Y1(floatValue, p0dVar.G, bm.M(36.0f));
                p0dVar.n = bm.Y1(floatValue, p0dVar.G, bm.M(64.0f));
                p0dVar.r = bm.Y1(floatValue, 0, bm.M(50.0f));
                p0dVar.s = bm.Y1(floatValue, 0, bm.M(20.0f));
                p0dVar.w = bm.Y1(floatValue, 0, 0);
                p0dVar.x = bm.Y1(floatValue, 0, bm.M(-20.0f));
                p0dVar.y = bm.Y1(floatValue, 0, bm.M(-40.0f));
                p0dVar.invalidate();
                break;
        }
    }
}
