// default package

import android.animation.ValueAnimator;
import android.view.ViewGroup;
import java.io.Serializable;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class c64 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ c64(ViewGroup viewGroup, Serializable serializable, int i, byte b) {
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
                e64 e64Var = (e64) obj2;
                float[] fArr = (float[]) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                while (i < 3) {
                    e64Var.f[i] = bm.U1(fArr[i], i == i2 ? 1.0f : 0.0f, floatValue);
                    i++;
                }
                e64Var.a();
                break;
            case 1:
                w05 w05Var = (w05) obj2;
                int[] iArr = (int[]) obj;
                int round = Math.round(((Float) valueAnimator.getAnimatedValue()).floatValue() * i2);
                int i3 = iArr[0];
                if (round != i3) {
                    w05Var.q1.scrollBy(0, round - i3);
                    iArr[0] = round;
                    break;
                }
                break;
            case 2:
                h56 h56Var = (h56) obj2;
                h56Var.l1.a = hp2.f(((Float) valueAnimator.getAnimatedValue()).floatValue(), ((Integer) obj).intValue(), i2);
                d56 d56Var = h56Var.D0;
                if (d56Var != null) {
                    d56Var.invalidate();
                    break;
                }
                break;
            case 3:
                o58 o58Var = (o58) obj2;
                o58Var.b1.a = hp2.f(((Float) valueAnimator.getAnimatedValue()).floatValue(), ((Integer) obj).intValue(), i2);
                k58 k58Var = o58Var.u0;
                if (k58Var != null) {
                    k58Var.invalidate();
                    break;
                }
                break;
            default:
                ((nqa) obj2).e.U1.put(i2, (Float) valueAnimator.getAnimatedValue());
                ((qpa) obj).invalidate();
                break;
        }
    }

    public /* synthetic */ c64(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }
}
