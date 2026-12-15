// default package

import android.animation.ValueAnimator;
import android.view.ViewGroup;
import java.io.Serializable;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class f64 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ f64(ViewGroup viewGroup, Serializable serializable, int i, byte b) {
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
                h64 h64Var = (h64) obj2;
                float[] fArr = (float[]) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                while (i < 3) {
                    h64Var.f[i] = bm.U1(fArr[i], i == i2 ? 1.0f : 0.0f, floatValue);
                    i++;
                }
                h64Var.a();
                break;
            case 1:
                b15 b15Var = (b15) obj2;
                int[] iArr = (int[]) obj;
                int round = Math.round(((Float) valueAnimator.getAnimatedValue()).floatValue() * i2);
                int i3 = iArr[0];
                if (round != i3) {
                    b15Var.q1.scrollBy(0, round - i3);
                    iArr[0] = round;
                    break;
                }
                break;
            case 2:
                m56 m56Var = (m56) obj2;
                m56Var.l1.a = hp2.f(((Float) valueAnimator.getAnimatedValue()).floatValue(), ((Integer) obj).intValue(), i2);
                i56 i56Var = m56Var.D0;
                if (i56Var != null) {
                    i56Var.invalidate();
                    break;
                }
                break;
            case 3:
                u58 u58Var = (u58) obj2;
                u58Var.b1.a = hp2.f(((Float) valueAnimator.getAnimatedValue()).floatValue(), ((Integer) obj).intValue(), i2);
                q58 q58Var = u58Var.u0;
                if (q58Var != null) {
                    q58Var.invalidate();
                    break;
                }
                break;
            default:
                ((tqa) obj2).e.U1.put(i2, (Float) valueAnimator.getAnimatedValue());
                ((wpa) obj).invalidate();
                break;
        }
    }

    public /* synthetic */ f64(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }
}
