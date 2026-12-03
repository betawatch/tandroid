// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lsc implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ msc b;

    public /* synthetic */ lsc(msc mscVar, byte b) {
        this.a = b;
        this.b = mscVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        msc mscVar = this.b;
        switch (b) {
            case 0:
                mscVar.getClass();
                mscVar.R = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mscVar.a(mscVar.S, mscVar.T);
                break;
            default:
                mscVar.a0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mscVar.invalidate();
                break;
        }
    }
}
