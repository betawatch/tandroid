// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class jg0 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mg0 b;

    public /* synthetic */ jg0(mg0 mg0Var, byte b) {
        this.a = b;
        this.b = mg0Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        mg0 mg0Var = this.b;
        switch (b) {
            case 0:
                mg0Var.k0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mg0Var.I = true;
                mg0Var.invalidate();
                break;
            case 1:
                mg0Var.l0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mg0Var.I = true;
                mg0Var.invalidate();
                break;
            default:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mg0Var.w0 = floatValue;
                mg0Var.u0.setAlpha(floatValue);
                mg0Var.invalidate();
                break;
        }
    }
}
