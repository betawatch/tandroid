// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class se1 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ te1 b;

    public /* synthetic */ se1(te1 te1Var, byte b) {
        this.a = b;
        this.b = te1Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        te1 te1Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                te1Var.n = floatValue;
                te1Var.f.setTranslationX(floatValue * gl.M(16.0f));
                te1Var.d.setAlpha(te1Var.n);
                break;
            default:
                te1Var.F = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                int i = pqb.z6;
                kqb kqbVar = te1Var.b;
                int f = en2.f(te1Var.F, pqb.v0(i, kqbVar), pqb.v0(pqb.n6, kqbVar));
                te1Var.e.b(f);
                te1Var.f.setTextColor(f);
                break;
        }
    }
}
