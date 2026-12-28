// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class c9a implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ f9a b;

    public /* synthetic */ c9a(f9a f9aVar, byte b) {
        this.a = b;
        this.b = f9aVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        f9a f9aVar = this.b;
        switch (b) {
            case 0:
                f9aVar.P = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                f9aVar.a0.l0.invalidate();
                break;
            case 1:
                f9aVar.P = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                f9aVar.a0.l0.invalidate();
                break;
            default:
                f9aVar.P = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                f9aVar.a0.l0.invalidate();
                break;
        }
    }
}
