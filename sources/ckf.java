// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ckf implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fkf b;

    public /* synthetic */ ckf(fkf fkfVar, byte b) {
        this.a = b;
        this.b = fkfVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        fkf fkfVar = this.b;
        switch (b) {
            case 0:
                fkfVar.K = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                fkfVar.invalidate();
                break;
            case 1:
                fkfVar.x = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                fkfVar.invalidate();
                break;
            case 2:
                fkfVar.s = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                fkfVar.invalidate();
                break;
            default:
                fkfVar.r = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                fkfVar.invalidate();
                break;
        }
    }
}
