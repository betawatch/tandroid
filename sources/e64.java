// default package

import android.animation.ValueAnimator;
import android.view.ViewGroup;
import java.io.Serializable;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class e64 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ e64(ViewGroup viewGroup, Serializable serializable, int i, byte b) {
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
                g64 g64Var = (g64) obj2;
                float[] fArr = (float[]) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                while (i < 3) {
                    g64Var.f[i] = bm.U1(fArr[i], i == i2 ? 1.0f : 0.0f, floatValue);
                    i++;
                }
                g64Var.a();
                break;
            case 1:
                y05 y05Var = (y05) obj2;
                int[] iArr = (int[]) obj;
                int round = Math.round(((Float) valueAnimator.getAnimatedValue()).floatValue() * i2);
                int i3 = iArr[0];
                if (round != i3) {
                    y05Var.q1.scrollBy(0, round - i3);
                    iArr[0] = round;
                    break;
                }
                break;
            case 2:
                j56 j56Var = (j56) obj2;
                j56Var.l1.a = hp2.f(((Float) valueAnimator.getAnimatedValue()).floatValue(), ((Integer) obj).intValue(), i2);
                f56 f56Var = j56Var.D0;
                if (f56Var != null) {
                    f56Var.invalidate();
                    break;
                }
                break;
            case 3:
                r58 r58Var = (r58) obj2;
                r58Var.b1.a = hp2.f(((Float) valueAnimator.getAnimatedValue()).floatValue(), ((Integer) obj).intValue(), i2);
                n58 n58Var = r58Var.u0;
                if (n58Var != null) {
                    n58Var.invalidate();
                    break;
                }
                break;
            default:
                ((qqa) obj2).e.U1.put(i2, (Float) valueAnimator.getAnimatedValue());
                ((tpa) obj).invalidate();
                break;
        }
    }

    public /* synthetic */ e64(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }
}
