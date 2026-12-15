// default package

import android.animation.ValueAnimator;
import org.telegram.ui.Components.r;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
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
                mx3 mx3Var = (mx3) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mx3Var.d.setTranslationY(floatValue);
                float f = 1.0f - (floatValue / i2);
                mx3Var.V = f;
                if (i2 > 0 && ((i = mx3Var.L) == 2 || i == 3)) {
                    mx3Var.d.setAlpha(f);
                }
                mx3Var.c();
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
                kf9 kf9Var = (kf9) ((e52) obj).d;
                kf9Var.b.put(i2, f2);
                kf9Var.d = true;
                kf9Var.a.invalidate();
                break;
            case 4:
                fza fzaVar = (fza) obj;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                fzaVar.n = floatValue3;
                fzaVar.setAlpha((int) ((1.0f - floatValue3) * i2));
                fzaVar.p = true;
                fzaVar.invalidateSelf();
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
