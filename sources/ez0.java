// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class ez0 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mz0 b;

    public /* synthetic */ ez0(mz0 mz0Var, byte b) {
        this.a = b;
        this.b = mz0Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        mz0 mz0Var = this.b;
        switch (b) {
            case 0:
                mz0Var.c0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mz0Var.invalidate();
                break;
            case 1:
                mz0Var.P = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                break;
            default:
                mz0Var.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mz0Var.invalidate();
                break;
        }
    }
}
