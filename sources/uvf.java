// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class uvf implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wvf b;

    public /* synthetic */ uvf(wvf wvfVar, byte b) {
        this.a = b;
        this.b = wvfVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        wvf wvfVar = this.b;
        switch (b) {
            case 0:
                wvfVar.getClass();
                wvfVar.L = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                wvfVar.invalidate();
                wvfVar.a0.c();
                break;
            case 1:
                wvfVar.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wvfVar.invalidate();
                wvfVar.a0.c();
                break;
            case 2:
                wvfVar.getClass();
                wvfVar.L = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                wvfVar.invalidate();
                wvfVar.a0.c();
                break;
            case 3:
                wvfVar.I = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                wvfVar.invalidate();
                break;
            case 4:
                wvfVar.J = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                wvfVar.invalidate();
                break;
            default:
                wvfVar.I = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                wvfVar.invalidate();
                break;
        }
    }
}
