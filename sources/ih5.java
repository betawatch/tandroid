// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class ih5 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nh5 b;

    public /* synthetic */ ih5(nh5 nh5Var, byte b) {
        this.a = b;
        this.b = nh5Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        boolean z;
        byte b = this.a;
        nh5 nh5Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nh5Var.d0 = floatValue;
                nh5Var.e0.setAlpha(floatValue);
                nh5Var.a.invalidate();
                break;
            default:
                jh5 jh5Var = nh5Var.a;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (floatValue2 < 0.5f) {
                    z = false;
                } else {
                    floatValue2 -= 1.0f;
                    z = true;
                }
                if (z && !nh5Var.L0) {
                    nh5Var.A0.setAlpha(1.0f);
                    nh5Var.L0 = true;
                    jh5Var.d.a();
                }
                float f = floatValue2 * 180.0f;
                nh5Var.A0.setRotationY(f);
                jh5Var.d.setRotationY(f);
                break;
        }
    }
}
