// default package

import android.animation.ValueAnimator;
import org.telegram.ui.Components.r;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hy0 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ hy0(Object obj, int i, byte b) {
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
                ((ry0) obj).t0(i2, intValue, intValue);
                break;
            case 1:
                nx3 nx3Var = (nx3) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nx3Var.d.setTranslationY(floatValue);
                float f = 1.0f - (floatValue / i2);
                nx3Var.V = f;
                if (i2 > 0 && ((i = nx3Var.L) == 2 || i == 3)) {
                    nx3Var.d.setAlpha(f);
                }
                nx3Var.c();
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
                fh9 fh9Var = (fh9) ((y42) obj).d;
                fh9Var.b.put(i2, f2);
                fh9Var.d = true;
                fh9Var.a.invalidate();
                break;
            case 4:
                d1b d1bVar = (d1b) obj;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                d1bVar.n = floatValue3;
                d1bVar.setAlpha((int) ((1.0f - floatValue3) * i2));
                d1bVar.p = true;
                d1bVar.invalidateSelf();
                break;
            default:
                yd2 yd2Var = (yd2) obj;
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (yd2Var.getMessageObject() != null && yd2Var.getMessageObject().i1() == i2) {
                    yd2Var.setSelectedBackgroundProgress(floatValue4);
                    break;
                }
                break;
        }
    }
}
