// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ej3 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rl3 b;
    public final /* synthetic */ float c;

    public /* synthetic */ ej3(rl3 rl3Var, float f, byte b) {
        this.a = b;
        this.b = rl3Var;
        this.c = f;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        float f = this.c;
        rl3 rl3Var = this.b;
        switch (b) {
            case 0:
                rl3Var.f4(f, valueAnimator);
                break;
            default:
                rl3Var.T3(f, valueAnimator);
                break;
        }
    }
}
