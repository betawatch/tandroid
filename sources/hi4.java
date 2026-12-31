// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class hi4 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ oi4 b;

    public /* synthetic */ hi4(oi4 oi4Var, byte b) {
        this.a = b;
        this.b = oi4Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        oi4 oi4Var = this.b;
        switch (b) {
            case 0:
                oi4Var.y = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                oi4Var.invalidate();
                break;
            default:
                oi4Var.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                oi4Var.invalidate();
                break;
        }
    }
}
