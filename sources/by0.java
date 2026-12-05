// default package

import android.animation.ValueAnimator;
import org.telegram.ui.Components.r;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class by0 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ by0(Object obj, int i, byte b) {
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
                ((ly0) obj).s0(i2, intValue, intValue);
                break;
            case 1:
                pw3 pw3Var = (pw3) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                pw3Var.d.setTranslationY(floatValue);
                float f = 1.0f - (floatValue / i2);
                pw3Var.V = f;
                if (i2 > 0 && ((i = pw3Var.L) == 2 || i == 3)) {
                    pw3Var.d.setAlpha(f);
                }
                pw3Var.c();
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
                yc9 yc9Var = (yc9) ((z42) obj).d;
                yc9Var.b.put(i2, f2);
                yc9Var.d = true;
                yc9Var.a.invalidate();
                break;
            case 4:
                swa swaVar = (swa) obj;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                swaVar.n = floatValue3;
                swaVar.setAlpha((int) ((1.0f - floatValue3) * i2));
                swaVar.p = true;
                swaVar.invalidateSelf();
                break;
            default:
                ld2 ld2Var = (ld2) obj;
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (ld2Var.getMessageObject() != null && ld2Var.getMessageObject().f1() == i2) {
                    ld2Var.setSelectedBackgroundProgress(floatValue4);
                    break;
                }
                break;
        }
    }
}
