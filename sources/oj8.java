// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class oj8 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qj8 b;

    public /* synthetic */ oj8(qj8 qj8Var, byte b) {
        this.a = b;
        this.b = qj8Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        qj8 qj8Var = this.b;
        switch (b) {
            case 0:
                qj8Var.getClass();
                qj8Var.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qj8Var.invalidate();
                break;
            default:
                qj8Var.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qj8Var.invalidate();
                break;
        }
    }
}
