// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class im5 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nm5 b;

    public /* synthetic */ im5(nm5 nm5Var, byte b) {
        this.a = b;
        this.b = nm5Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        boolean z;
        byte b = this.a;
        nm5 nm5Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nm5Var.d0 = floatValue;
                nm5Var.e0.setAlpha(floatValue);
                nm5Var.a.invalidate();
                break;
            default:
                jm5 jm5Var = nm5Var.a;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (floatValue2 < 0.5f) {
                    z = false;
                } else {
                    floatValue2 -= 1.0f;
                    z = true;
                }
                if (z && !nm5Var.L0) {
                    nm5Var.A0.setAlpha(1.0f);
                    nm5Var.L0 = true;
                    jm5Var.d.a();
                }
                float f = floatValue2 * 180.0f;
                nm5Var.A0.setRotationY(f);
                jm5Var.d.setRotationY(f);
                break;
        }
    }
}
