// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final /* synthetic */ class qd3 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yd3 b;

    public /* synthetic */ qd3(yd3 yd3Var, od9 od9Var, byte b) {
        this.a = b;
        this.b = yd3Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        yd3 yd3Var = this.b;
        switch (b) {
            case 0:
                yd3Var.Q();
                break;
            default:
                yd3Var.M();
                break;
        }
    }
}
