// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gwe implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ iwe b;

    public /* synthetic */ gwe(iwe iweVar, byte b) {
        this.a = b;
        this.b = iweVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        iwe iweVar = this.b;
        switch (b) {
            case 0:
                zc zcVar = iweVar.f;
                zcVar.setScaleX(Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue()));
                zcVar.setScaleY(Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue()));
                zcVar.invalidate();
                break;
            default:
                iweVar.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                iweVar.h();
                break;
        }
    }
}
