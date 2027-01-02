// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class nf1 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ of1 b;

    public /* synthetic */ nf1(of1 of1Var, byte b) {
        this.a = b;
        this.b = of1Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        of1 of1Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                of1Var.n = floatValue;
                of1Var.f.setTranslationX(floatValue * pm.M(16.0f));
                of1Var.d.setAlpha(of1Var.n);
                break;
            default:
                of1Var.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                int i = eve.t6;
                ave aveVar = of1Var.b;
                int f = im2.f(of1Var.J, eve.u0(i, aveVar), eve.u0(eve.h6, aveVar));
                of1Var.e.b(f);
                of1Var.f.setTextColor(f);
                break;
        }
    }
}
