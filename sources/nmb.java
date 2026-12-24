// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final /* synthetic */ class nmb implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xnb b;

    public /* synthetic */ nmb(xnb xnbVar, byte b) {
        this.a = b;
        this.b = xnbVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        xnb xnbVar = this.b;
        switch (b) {
            case 0:
                xnbVar.N0.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 1:
                xnbVar.s1.setAppearProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 2:
                xnbVar.s1.setAppearProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 3:
                xnbVar.t1.setAppearProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 4:
                xnbVar.t1.setAppearProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            default:
                xnbVar.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xnbVar.m();
                xnbVar.r.invalidate();
                xnbVar.n.invalidate();
                break;
        }
    }
}
