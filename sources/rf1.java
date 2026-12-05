// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rf1 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sf1 b;

    public /* synthetic */ rf1(sf1 sf1Var, byte b) {
        this.a = b;
        this.b = sf1Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        sf1 sf1Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                sf1Var.n = floatValue;
                sf1Var.f.setTranslationX(floatValue * pl.M(16.0f));
                sf1Var.d.setAlpha(sf1Var.n);
                break;
            default:
                sf1Var.F = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                int i = lvb.z6;
                hvb hvbVar = sf1Var.b;
                int f = mo2.f(sf1Var.F, lvb.v0(i, hvbVar), lvb.v0(lvb.n6, hvbVar));
                sf1Var.e.b(f);
                sf1Var.f.setTextColor(f);
                break;
        }
    }
}
