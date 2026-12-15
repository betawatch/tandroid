// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final /* synthetic */ class ne3 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ve3 b;

    public /* synthetic */ ne3(ve3 ve3Var, hh9 hh9Var, byte b) {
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
