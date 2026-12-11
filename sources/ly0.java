// default package

import android.animation.ValueAnimator;
import org.telegram.ui.Components.r;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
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
                vw3 vw3Var = (vw3) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vw3Var.d.setTranslationY(floatValue);
                float f = 1.0f - (floatValue / i2);
                vw3Var.V = f;
                if (i2 > 0 && ((i = vw3Var.L) == 2 || i == 3)) {
                    vw3Var.d.setAlpha(f);
                }
                vw3Var.c();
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
                ce9 ce9Var = (ce9) ((e52) obj).d;
                ce9Var.b.put(i2, f2);
                ce9Var.d = true;
                ce9Var.a.invalidate();
                break;
            case 4:
                qxa qxaVar = (qxa) obj;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qxaVar.n = floatValue3;
                qxaVar.setAlpha((int) ((1.0f - floatValue3) * i2));
                qxaVar.p = true;
                qxaVar.invalidateSelf();
                break;
            default:
                td2 td2Var = (td2) obj;
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (td2Var.getMessageObject() != null && td2Var.getMessageObject().f1() == i2) {
                    td2Var.setSelectedBackgroundProgress(floatValue4);
                    break;
                }
                break;
        }
    }
}
