// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class ie3 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qe3 b;

    public /* synthetic */ ie3(qe3 qe3Var, kg9 kg9Var, byte b) {
        this.a = b;
        this.b = qe3Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        qe3 qe3Var = this.b;
        switch (b) {
            case 0:
                qe3Var.Q();
                break;
            default:
                qe3Var.M();
                break;
        }
    }
}
