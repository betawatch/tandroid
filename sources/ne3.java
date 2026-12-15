// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final /* synthetic */ class ne3 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ve3 b;

    public /* synthetic */ ne3(ve3 ve3Var, bh9 bh9Var, byte b) {
        this.a = b;
        this.b = ve3Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ve3 ve3Var = this.b;
        switch (b) {
            case 0:
                ve3Var.Q();
                break;
            default:
                ve3Var.M();
                break;
        }
    }
}
