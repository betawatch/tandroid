// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class le5 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qe5 b;

    public /* synthetic */ le5(qe5 qe5Var, byte b) {
        this.a = b;
        this.b = qe5Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        boolean z;
        byte b = this.a;
        qe5 qe5Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qe5Var.d0 = floatValue;
                qe5Var.e0.setAlpha(floatValue);
                qe5Var.a.invalidate();
                break;
            default:
                me5 me5Var = qe5Var.a;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (floatValue2 < 0.5f) {
                    z = false;
                } else {
                    floatValue2 -= 1.0f;
                    z = true;
                }
                if (z && !qe5Var.L0) {
                    qe5Var.A0.setAlpha(1.0f);
                    qe5Var.L0 = true;
                    me5Var.d.a();
                }
                float f = floatValue2 * 180.0f;
                qe5Var.A0.setRotationY(f);
                me5Var.d.setRotationY(f);
                break;
        }
    }
}
