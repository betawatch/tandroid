// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class awf implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dwf b;

    public /* synthetic */ awf(dwf dwfVar, byte b) {
        this.a = b;
        this.b = dwfVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        dwf dwfVar = this.b;
        switch (b) {
            case 0:
                dwfVar.K = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                dwfVar.invalidate();
                break;
            case 1:
                dwfVar.x = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                dwfVar.invalidate();
                break;
            case 2:
                dwfVar.s = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                dwfVar.invalidate();
                break;
            default:
                dwfVar.r = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                dwfVar.invalidate();
                break;
        }
    }
}
