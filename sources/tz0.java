// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tz0 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ tz0(Object obj, int i, byte b) {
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
                ((d01) obj).t0(i2, intValue, intValue);
                break;
            case 1:
                a14 a14Var = (a14) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                a14Var.d.setTranslationY(floatValue);
                float f = 1.0f - (floatValue / i2);
                a14Var.b0 = f;
                if (i2 > 0 && ((i = a14Var.O) == 2 || i == 3)) {
                    a14Var.d.setAlpha(f);
                }
                a14Var.c();
                break;
            case 2:
                Float f2 = (Float) valueAnimator.getAnimatedValue();
                um9 um9Var = (um9) ((v62) obj).d;
                um9Var.b.put(i2, f2);
                um9Var.d = true;
                um9Var.a.invalidate();
                break;
            case 3:
                s7b s7bVar = (s7b) obj;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                s7bVar.n = floatValue2;
                s7bVar.setAlpha((int) ((1.0f - floatValue2) * i2));
                s7bVar.p = true;
                s7bVar.invalidateSelf();
                break;
            default:
                vf2 vf2Var = (vf2) obj;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (vf2Var.getMessageObject() != null && vf2Var.getMessageObject().i1() == i2) {
                    vf2Var.setSelectedBackgroundProgress(floatValue3);
                    break;
                }
                break;
        }
    }
}
