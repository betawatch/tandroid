// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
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
                int i = ctb.z6;
                ysb ysbVar = ff1Var.b;
                int f = yn2.f(ff1Var.F, ctb.v0(i, ysbVar), ctb.v0(ctb.n6, ysbVar));
                ff1Var.e.b(f);
                ff1Var.f.setTextColor(f);
                break;
        }
    }
}
