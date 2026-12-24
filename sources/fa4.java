// default package

import android.animation.ValueAnimator;
import android.view.ViewGroup;
import java.io.Serializable;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fa4 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ fa4(ViewGroup viewGroup, Serializable serializable, int i, byte b) {
        this.a = b;
        this.c = viewGroup;
        this.d = serializable;
        this.b = i;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        int i = 0;
        Object obj = this.d;
        int i2 = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                ha4 ha4Var = (ha4) obj2;
                float[] fArr = (float[]) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                while (i < 3) {
                    ha4Var.f[i] = cn.V1(fArr[i], i == i2 ? 1.0f : 0.0f, floatValue);
                    i++;
                }
                ha4Var.a();
                break;
            case 1:
                j65 j65Var = (j65) obj2;
                int[] iArr = (int[]) obj;
                int round = Math.round(((Float) valueAnimator.getAnimatedValue()).floatValue() * i2);
                int i3 = iArr[0];
                if (round != i3) {
                    j65Var.t1.scrollBy(0, round - i3);
                    iArr[0] = round;
                    break;
                }
                break;
            case 2:
                zb6 zb6Var = (zb6) obj2;
                zb6Var.p1.a = or2.f(((Float) valueAnimator.getAnimatedValue()).floatValue(), ((Integer) obj).intValue(), i2);
                vb6 vb6Var = zb6Var.G0;
                if (vb6Var != null) {
                    vb6Var.invalidate();
                    break;
                }
                break;
            case 3:
                xd8 xd8Var = (xd8) obj2;
                xd8Var.g1.a = or2.f(((Float) valueAnimator.getAnimatedValue()).floatValue(), ((Integer) obj).intValue(), i2);
                gd8 gd8Var = xd8Var.x0;
                if (gd8Var != null) {
                    gd8Var.invalidate();
                    break;
                }
                break;
            default:
                ((c0b) obj2).e.F1.put(i2, (Float) valueAnimator.getAnimatedValue());
                ((kza) obj).invalidate();
                break;
        }
    }

    public /* synthetic */ fa4(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }
}
