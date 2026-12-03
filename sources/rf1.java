// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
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
                sf1Var.f.setTranslationX(floatValue * ol.M(16.0f));
                sf1Var.d.setAlpha(sf1Var.n);
                break;
            default:
                sf1Var.F = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                int i = wtb.z6;
                rtb rtbVar = sf1Var.b;
                int f = lo2.f(sf1Var.F, wtb.v0(i, rtbVar), wtb.v0(wtb.n6, rtbVar));
                sf1Var.e.b(f);
                sf1Var.f.setTextColor(f);
                break;
        }
    }
}
