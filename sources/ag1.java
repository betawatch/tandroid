// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ag1 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bg1 b;

    public /* synthetic */ ag1(bg1 bg1Var, byte b) {
        this.a = b;
        this.b = bg1Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        bg1 bg1Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                bg1Var.n = floatValue;
                bg1Var.f.setTranslationX(floatValue * bm.M(16.0f));
                bg1Var.d.setAlpha(bg1Var.n);
                break;
            default:
                bg1Var.G = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                int i = p0c.t6;
                k0c k0cVar = bg1Var.b;
                int f = fp2.f(bg1Var.G, p0c.u0(i, k0cVar), p0c.u0(p0c.h6, k0cVar));
                bg1Var.e.b(f);
                bg1Var.f.setTextColor(f);
                break;
        }
    }
}
