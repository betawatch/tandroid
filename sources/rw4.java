// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final /* synthetic */ class rw4 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ an0 b;

    public /* synthetic */ rw4(an0 an0Var, byte b) {
        this.a = b;
        this.b = an0Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        an0 an0Var = this.b;
        switch (b) {
            case 0:
                ((cx4) an0Var.c).invalidate();
                break;
            default:
                ((cx4) an0Var.c).invalidate();
                break;
        }
    }
}
