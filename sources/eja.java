// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class eja implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hja b;

    public /* synthetic */ eja(hja hjaVar, byte b) {
        this.a = b;
        this.b = hjaVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        hja hjaVar = this.b;
        switch (b) {
            case 0:
                hjaVar.P = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hjaVar.a0.l0.invalidate();
                break;
            case 1:
                hjaVar.P = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hjaVar.a0.l0.invalidate();
                break;
            default:
                hjaVar.P = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hjaVar.a0.l0.invalidate();
                break;
        }
    }
}
