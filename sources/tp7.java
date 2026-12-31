// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class tp7 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rq7 b;

    public /* synthetic */ tp7(rq7 rq7Var, byte b) {
        this.a = b;
        this.b = rq7Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        rq7 rq7Var = this.b;
        switch (b) {
            case 0:
                rq7Var.I = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                rq7Var.m2();
                break;
            default:
                rq7Var.v1();
                break;
        }
    }
}
