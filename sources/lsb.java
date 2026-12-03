// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lsb implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ msb b;

    public /* synthetic */ lsb(msb msbVar, byte b) {
        this.a = b;
        this.b = msbVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        msb msbVar = this.b;
        switch (b) {
            case 0:
                msbVar.G = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                msbVar.invalidate();
                break;
            case 1:
                msbVar.G = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                msbVar.invalidate();
                break;
            case 2:
                msbVar.f = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                msbVar.invalidate();
                break;
            case 3:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                msbVar.s = floatValue;
                msbVar.x = (int) ((msbVar.h * floatValue) + 0.0f);
                msbVar.invalidate();
                break;
            default:
                msbVar.w = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                msbVar.y = msbVar.r + ((int) Math.ceil((msbVar.n - r0) * r4));
                msbVar.invalidate();
                break;
        }
    }
}
