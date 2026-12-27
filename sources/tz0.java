// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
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
                b14 b14Var = (b14) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                b14Var.d.setTranslationY(floatValue);
                float f = 1.0f - (floatValue / i2);
                b14Var.b0 = f;
                if (i2 > 0 && ((i = b14Var.O) == 2 || i == 3)) {
                    b14Var.d.setAlpha(f);
                }
                b14Var.c();
                break;
            case 2:
                Float f2 = (Float) valueAnimator.getAnimatedValue();
                tn9 tn9Var = (tn9) ((w62) obj).d;
                tn9Var.b.put(i2, f2);
                tn9Var.d = true;
                tn9Var.a.invalidate();
                break;
            case 3:
                r8b r8bVar = (r8b) obj;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                r8bVar.n = floatValue2;
                r8bVar.setAlpha((int) ((1.0f - floatValue2) * i2));
                r8bVar.p = true;
                r8bVar.invalidateSelf();
                break;
            default:
                wf2 wf2Var = (wf2) obj;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (wf2Var.getMessageObject() != null && wf2Var.getMessageObject().i1() == i2) {
                    wf2Var.setSelectedBackgroundProgress(floatValue3);
                    break;
                }
                break;
        }
    }
}
