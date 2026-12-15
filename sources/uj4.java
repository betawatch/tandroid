// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class uj4 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bk4 b;

    public /* synthetic */ uj4(bk4 bk4Var, byte b) {
        this.a = b;
        this.b = bk4Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        bk4 bk4Var = this.b;
        switch (b) {
            case 0:
                bk4Var.y = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                bk4Var.invalidate();
                break;
            default:
                bk4Var.E = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                bk4Var.invalidate();
                break;
        }
    }
}
