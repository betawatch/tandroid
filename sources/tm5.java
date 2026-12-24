// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tm5 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ym5 b;

    public /* synthetic */ tm5(ym5 ym5Var, byte b) {
        this.a = b;
        this.b = ym5Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        boolean z;
        byte b = this.a;
        ym5 ym5Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ym5Var.d0 = floatValue;
                ym5Var.e0.setAlpha(floatValue);
                ym5Var.a.invalidate();
                break;
            default:
                um5 um5Var = ym5Var.a;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (floatValue2 < 0.5f) {
                    z = false;
                } else {
                    floatValue2 -= 1.0f;
                    z = true;
                }
                if (z && !ym5Var.L0) {
                    ym5Var.A0.setAlpha(1.0f);
                    ym5Var.L0 = true;
                    um5Var.d.a();
                }
                float f = floatValue2 * 180.0f;
                ym5Var.A0.setRotationY(f);
                um5Var.d.setRotationY(f);
                break;
        }
    }
}
