// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class f5b implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ i5b b;

    public /* synthetic */ f5b(i5b i5bVar, byte b) {
        this.a = b;
        this.b = i5bVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        i5b i5bVar = this.b;
        switch (b) {
            case 0:
                i5bVar.I = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                i5bVar.invalidate();
                break;
            case 1:
                i5bVar.m(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            default:
                i5bVar.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                i5bVar.invalidate();
                break;
        }
    }
}
