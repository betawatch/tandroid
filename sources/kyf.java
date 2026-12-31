// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final /* synthetic */ class kyf implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wzf b;

    public /* synthetic */ kyf(wzf wzfVar, byte b) {
        this.a = b;
        this.b = wzfVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        wzf wzfVar = this.b;
        switch (b) {
            case 0:
                wzfVar.c1(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            default:
                wzfVar.T0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wzfVar.m1();
                break;
        }
    }
}
