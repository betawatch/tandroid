// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ty0 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ ty0(Object obj, int i, byte b) {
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
                ((dz0) obj).t0(i2, intValue, intValue);
                break;
            case 1:
                zx3 zx3Var = (zx3) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zx3Var.d.setTranslationY(floatValue);
                float f = 1.0f - (floatValue / i2);
                zx3Var.b0 = f;
                if (i2 > 0 && ((i = zx3Var.O) == 2 || i == 3)) {
                    zx3Var.d.setAlpha(f);
                }
                zx3Var.c();
                break;
            case 2:
                Float f2 = (Float) valueAnimator.getAnimatedValue();
                pe9 pe9Var = (pe9) ((y42) obj).d;
                pe9Var.b.put(i2, f2);
                pe9Var.d = true;
                pe9Var.a.invalidate();
                break;
            case 3:
                pxa pxaVar = (pxa) obj;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                pxaVar.n = floatValue2;
                pxaVar.setAlpha((int) ((1.0f - floatValue2) * i2));
                pxaVar.p = true;
                pxaVar.invalidateSelf();
                break;
            default:
                od2 od2Var = (od2) obj;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (od2Var.getMessageObject() != null && od2Var.getMessageObject().j1() == i2) {
                    od2Var.setSelectedBackgroundProgress(floatValue3);
                    break;
                }
                break;
        }
    }
}
