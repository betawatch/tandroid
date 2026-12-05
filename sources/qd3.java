// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final /* synthetic */ class qd3 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yd3 b;

    public /* synthetic */ qd3(yd3 yd3Var, ue9 ue9Var, byte b) {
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
