// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class pc5 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uc5 b;

    public /* synthetic */ pc5(uc5 uc5Var, byte b) {
        this.a = b;
        this.b = uc5Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        boolean z;
        byte b = this.a;
        uc5 uc5Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                uc5Var.d0 = floatValue;
                uc5Var.e0.setAlpha(floatValue);
                uc5Var.a.invalidate();
                break;
            default:
                qc5 qc5Var = uc5Var.a;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (floatValue2 < 0.5f) {
                    z = false;
                } else {
                    floatValue2 -= 1.0f;
                    z = true;
                }
                if (z && !uc5Var.L0) {
                    uc5Var.A0.setAlpha(1.0f);
                    uc5Var.L0 = true;
                    qc5Var.d.a();
                }
                float f = floatValue2 * 180.0f;
                uc5Var.A0.setRotationY(f);
                qc5Var.d.setRotationY(f);
                break;
        }
    }
}
