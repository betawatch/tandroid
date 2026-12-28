// default package

import android.animation.ValueAnimator;
import android.view.ViewGroup;
import java.io.Serializable;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class j64 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ j64(ViewGroup viewGroup, Serializable serializable, int i, byte b) {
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
                l64 l64Var = (l64) obj2;
                float[] fArr = (float[]) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                while (i < 3) {
                    l64Var.f[i] = nm.V1(fArr[i], i == i2 ? 1.0f : 0.0f, floatValue);
                    i++;
                }
                l64Var.a();
                break;
            case 1:
                b25 b25Var = (b25) obj2;
                int[] iArr = (int[]) obj;
                int round = Math.round(((Float) valueAnimator.getAnimatedValue()).floatValue() * i2);
                int i3 = iArr[0];
                if (round != i3) {
                    b25Var.q1.scrollBy(0, round - i3);
                    iArr[0] = round;
                    break;
                }
                break;
            case 2:
                t56 t56Var = (t56) obj2;
                t56Var.p1.a = ro2.f(((Float) valueAnimator.getAnimatedValue()).floatValue(), ((Integer) obj).intValue(), i2);
                p56 p56Var = t56Var.G0;
                if (p56Var != null) {
                    p56Var.invalidate();
                    break;
                }
                break;
            case 3:
                y58 y58Var = (y58) obj2;
                y58Var.g1.a = ro2.f(((Float) valueAnimator.getAnimatedValue()).floatValue(), ((Integer) obj).intValue(), i2);
                h58 h58Var = y58Var.x0;
                if (h58Var != null) {
                    h58Var.invalidate();
                    break;
                }
                break;
            default:
                ((dpa) obj2).e.F1.put(i2, (Float) valueAnimator.getAnimatedValue());
                ((roa) obj).invalidate();
                break;
        }
    }

    public /* synthetic */ j64(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }
}
