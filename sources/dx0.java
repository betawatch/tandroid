// default package

import android.animation.ValueAnimator;
import org.telegram.ui.Components.r;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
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
                su3 su3Var = (su3) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                su3Var.d.setTranslationY(floatValue);
                float f = i2;
                float f2 = 1.0f - (floatValue / f);
                su3Var.S = f2;
                if (i2 > 0 && ((i = su3Var.M) == 2 || i == 3)) {
                    su3Var.d.setAlpha(f2);
                }
                su3Var.c(floatValue - f);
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
                q89 q89Var = (q89) ((w32) obj).d;
                q89Var.b.put(i2, f3);
                q89Var.d = true;
                q89Var.a.invalidate();
                break;
            case 4:
                zra zraVar = (zra) obj;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zraVar.n = floatValue3;
                zraVar.setAlpha((int) ((1.0f - floatValue3) * i2));
                zraVar.p = true;
                zraVar.invalidateSelf();
                break;
            default:
                ec2 ec2Var = (ec2) obj;
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (ec2Var.getMessageObject() != null && ec2Var.getMessageObject().e1() == i2) {
                    ec2Var.setSelectedBackgroundProgress(floatValue4);
                    break;
                }
                break;
        }
    }
}
