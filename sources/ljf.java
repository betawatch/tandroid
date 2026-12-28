// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ljf implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mjf b;

    public /* synthetic */ ljf(mjf mjfVar, byte b) {
        this.a = b;
        this.b = mjfVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        mjf mjfVar = this.b;
        switch (b) {
            case 0:
                mjfVar.getClass();
                mjfVar.U = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mjfVar.a(mjfVar.V, mjfVar.W);
                break;
            default:
                mjfVar.d0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mjfVar.invalidate();
                break;
        }
    }
}
