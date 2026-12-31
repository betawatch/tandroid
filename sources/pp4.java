// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class pp4 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rp4 b;

    public /* synthetic */ pp4(rp4 rp4Var, byte b) {
        this.a = b;
        this.b = rp4Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        rp4 rp4Var = this.b;
        switch (b) {
            case 0:
                rp4Var.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                rp4Var.invalidate();
                break;
            case 1:
                rp4Var.getClass();
                rp4Var.w = Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                rp4Var.invalidate();
                break;
            default:
                rp4Var.n = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                rp4Var.invalidate();
                break;
        }
    }
}
