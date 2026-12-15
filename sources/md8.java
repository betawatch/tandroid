// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final /* synthetic */ class md8 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bf8 b;

    public /* synthetic */ md8(bf8 bf8Var, byte b) {
        this.a = b;
        this.b = bf8Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        bf8 bf8Var = this.b;
        switch (b) {
            case 0:
                bf8Var.i2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                bf8Var.invalidate();
                break;
            case 1:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                bf8Var.U2 = floatValue;
                bf8Var.S2.setTransitionProgress(floatValue);
                break;
            default:
                bf8Var.x0(valueAnimator);
                break;
        }
    }
}
