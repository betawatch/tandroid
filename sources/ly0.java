// default package

import android.animation.ValueAnimator;
import org.telegram.ui.Components.r;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ly0 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ ly0(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i;
        byte b = this.a;
        int i2 = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                int intValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                ((vy0) obj).s0(i2, intValue, intValue);
                break;
            case 1:
                lx3 lx3Var = (lx3) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                lx3Var.d.setTranslationY(floatValue);
                float f = 1.0f - (floatValue / i2);
                lx3Var.V = f;
                if (i2 > 0 && ((i = lx3Var.L) == 2 || i == 3)) {
                    lx3Var.d.setAlpha(f);
                }
                lx3Var.c();
                break;
            case 2:
                r rVar = (r) obj;
                if (i2 == rVar.v0) {
                    float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                    if (floatValue2 >= 0.5f) {
                        floatValue2 -= 1.0f;
                    }
                    rVar.y.setRotationY(floatValue2 * 180.0f);
                    break;
                }
                break;
            case 3:
                Float f2 = (Float) valueAnimator.getAnimatedValue();
                hf9 hf9Var = (hf9) ((e52) obj).d;
                hf9Var.b.put(i2, f2);
                hf9Var.d = true;
                hf9Var.a.invalidate();
                break;
            case 4:
                cza czaVar = (cza) obj;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                czaVar.n = floatValue3;
                czaVar.setAlpha((int) ((1.0f - floatValue3) * i2));
                czaVar.p = true;
                czaVar.invalidateSelf();
                break;
            default:
                yd2 yd2Var = (yd2) obj;
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (yd2Var.getMessageObject() != null && yd2Var.getMessageObject().f1() == i2) {
                    yd2Var.setSelectedBackgroundProgress(floatValue4);
                    break;
                }
                break;
        }
    }
}
