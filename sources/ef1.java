// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ef1 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ff1 b;

    public /* synthetic */ ef1(ff1 ff1Var, byte b) {
        this.a = b;
        this.b = ff1Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ff1 ff1Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ff1Var.n = floatValue;
                ff1Var.f.setTranslationX(floatValue * gl.M(16.0f));
                ff1Var.d.setAlpha(ff1Var.n);
                break;
            default:
                ff1Var.F = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                int i = etb.z6;
                atb atbVar = ff1Var.b;
                int f = yn2.f(ff1Var.F, etb.v0(i, atbVar), etb.v0(etb.n6, atbVar));
                ff1Var.e.b(f);
                ff1Var.f.setTextColor(f);
                break;
        }
    }
}
