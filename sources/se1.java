// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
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
                te1Var.f.setTranslationX(floatValue * hl.M(16.0f));
                te1Var.d.setAlpha(te1Var.n);
                break;
            default:
                te1Var.F = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                int i = xrb.z6;
                trb trbVar = te1Var.b;
                int f = fn2.f(te1Var.F, xrb.v0(i, trbVar), xrb.v0(xrb.n6, trbVar));
                te1Var.e.b(f);
                te1Var.f.setTextColor(f);
                break;
        }
    }
}
