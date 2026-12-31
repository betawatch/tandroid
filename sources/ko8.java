// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class ko8 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ no8 b;

    public /* synthetic */ ko8(no8 no8Var, byte b) {
        this.a = b;
        this.b = no8Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        no8 no8Var = this.b;
        switch (b) {
            case 0:
                no8Var.b = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                no8Var.c(true);
                break;
            default:
                no8Var.getClass();
                no8Var.I = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                no8Var.c(true);
                break;
        }
    }
}
