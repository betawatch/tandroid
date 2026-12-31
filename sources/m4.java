// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class m4 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ q4 b;

    public /* synthetic */ m4(q4 q4Var, byte b) {
        this.a = b;
        this.b = q4Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        q4 q4Var = this.b;
        switch (b) {
            case 0:
                q4Var.N = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                q4Var.invalidate();
                q4Var.S = null;
                break;
            case 1:
                q4Var.O = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                q4Var.invalidate();
                q4Var.T = null;
                break;
            default:
                q4Var.d0.b(((Integer) valueAnimator.getAnimatedValue()).intValue());
                break;
        }
    }
}
