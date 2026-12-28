// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class phe implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qhe b;

    public /* synthetic */ phe(qhe qheVar, byte b) {
        this.a = b;
        this.b = qheVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        qhe qheVar = this.b;
        switch (b) {
            case 0:
                qheVar.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qheVar.invalidate();
                break;
            case 1:
                qheVar.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qheVar.invalidate();
                break;
            case 2:
                qheVar.f = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qheVar.invalidate();
                break;
            case 3:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qheVar.s = floatValue;
                qheVar.x = (int) ((qheVar.h * floatValue) + 0.0f);
                qheVar.invalidate();
                break;
            default:
                qheVar.w = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qheVar.y = qheVar.r + ((int) Math.ceil((qheVar.n - r0) * r4));
                qheVar.invalidate();
                break;
        }
    }
}
