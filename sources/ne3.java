// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final /* synthetic */ class ne3 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ve3 b;

    public /* synthetic */ ne3(ve3 ve3Var, fh9 fh9Var, byte b) {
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
