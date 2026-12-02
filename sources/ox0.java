// default package

import android.animation.ValueAnimator;
import org.telegram.ui.Components.r;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ox0 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ ox0(Object obj, int i, byte b) {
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
                ((yx0) obj).s0(i2, intValue, intValue);
                break;
            case 1:
                tv3 tv3Var = (tv3) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                tv3Var.d.setTranslationY(floatValue);
                float f = 1.0f - (floatValue / i2);
                tv3Var.V = f;
                if (i2 > 0 && ((i = tv3Var.L) == 2 || i == 3)) {
                    tv3Var.d.setAlpha(f);
                }
                tv3Var.c();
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
                ya9 ya9Var = (ya9) ((m42) obj).d;
                ya9Var.b.put(i2, f2);
                ya9Var.d = true;
                ya9Var.a.invalidate();
                break;
            case 4:
                mua muaVar = (mua) obj;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                muaVar.n = floatValue3;
                muaVar.setAlpha((int) ((1.0f - floatValue3) * i2));
                muaVar.p = true;
                muaVar.invalidateSelf();
                break;
            default:
                yc2 yc2Var = (yc2) obj;
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (yc2Var.getMessageObject() != null && yc2Var.getMessageObject().e1() == i2) {
                    yc2Var.setSelectedBackgroundProgress(floatValue4);
                    break;
                }
                break;
        }
    }
}
