// default package

import android.animation.ValueAnimator;
import org.telegram.ui.Components.r;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dx0 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ dx0(Object obj, int i, byte b) {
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
                ((nx0) obj).x0(i2, intValue, intValue);
                break;
            case 1:
                vu3 vu3Var = (vu3) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vu3Var.d.setTranslationY(floatValue);
                float f = i2;
                float f2 = 1.0f - (floatValue / f);
                vu3Var.S = f2;
                if (i2 > 0 && ((i = vu3Var.M) == 2 || i == 3)) {
                    vu3Var.d.setAlpha(f2);
                }
                vu3Var.c(floatValue - f);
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
                Float f3 = (Float) valueAnimator.getAnimatedValue();
                w99 w99Var = (w99) ((w32) obj).d;
                w99Var.b.put(i2, f3);
                w99Var.d = true;
                w99Var.a.invalidate();
                break;
            case 4:
                hta htaVar = (hta) obj;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                htaVar.n = floatValue3;
                htaVar.setAlpha((int) ((1.0f - floatValue3) * i2));
                htaVar.p = true;
                htaVar.invalidateSelf();
                break;
            default:
                fc2 fc2Var = (fc2) obj;
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (fc2Var.getMessageObject() != null && fc2Var.getMessageObject().e1() == i2) {
                    fc2Var.setSelectedBackgroundProgress(floatValue4);
                    break;
                }
                break;
        }
    }
}
