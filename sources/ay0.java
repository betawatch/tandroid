// default package

import android.animation.ValueAnimator;
import org.telegram.ui.Components.r;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ay0 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ ay0(Object obj, int i, byte b) {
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
                ((ky0) obj).s0(i2, intValue, intValue);
                break;
            case 1:
                nw3 nw3Var = (nw3) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nw3Var.d.setTranslationY(floatValue);
                float f = 1.0f - (floatValue / i2);
                nw3Var.V = f;
                if (i2 > 0 && ((i = nw3Var.L) == 2 || i == 3)) {
                    nw3Var.d.setAlpha(f);
                }
                nw3Var.c();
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
                qb9 qb9Var = (qb9) ((z42) obj).d;
                qb9Var.b.put(i2, f2);
                qb9Var.d = true;
                qb9Var.a.invalidate();
                break;
            case 4:
                fva fvaVar = (fva) obj;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                fvaVar.n = floatValue3;
                fvaVar.setAlpha((int) ((1.0f - floatValue3) * i2));
                fvaVar.p = true;
                fvaVar.invalidateSelf();
                break;
            default:
                ld2 ld2Var = (ld2) obj;
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (ld2Var.getMessageObject() != null && ld2Var.getMessageObject().e1() == i2) {
                    ld2Var.setSelectedBackgroundProgress(floatValue4);
                    break;
                }
                break;
        }
    }
}
