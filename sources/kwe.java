// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kwe implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mwe b;

    public /* synthetic */ kwe(mwe mweVar, byte b) {
        this.a = b;
        this.b = mweVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        mwe mweVar = this.b;
        switch (b) {
            case 0:
                mweVar.b0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mweVar.h();
                mweVar.g();
                break;
            default:
                mweVar.P = Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                mweVar.h.invalidate();
                break;
        }
    }
}
