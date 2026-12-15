// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final /* synthetic */ class ne3 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ve3 b;

    public /* synthetic */ ne3(ve3 ve3Var, eh9 eh9Var, byte b) {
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
