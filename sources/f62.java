// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class f62 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ j62 b;

    public /* synthetic */ f62(j62 j62Var, byte b) {
        this.a = b;
        this.b = j62Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        j62 j62Var = this.b;
        switch (b) {
            case 0:
                j62Var.K = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                j62Var.invalidate();
                break;
            default:
                j62Var.K = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                j62Var.invalidate();
                break;
        }
    }
}
