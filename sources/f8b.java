// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class f8b implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ i8b b;

    public /* synthetic */ f8b(i8b i8bVar, byte b) {
        this.a = b;
        this.b = i8bVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        i8b i8bVar = this.b;
        switch (b) {
            case 0:
                i8bVar.F = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                i8bVar.invalidate();
                break;
            case 1:
                i8bVar.m(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            default:
                i8bVar.E = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                i8bVar.invalidate();
                break;
        }
    }
}
