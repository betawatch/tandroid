// default package

import android.animation.ValueAnimator;
import android.view.ViewGroup;
import java.io.Serializable;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class o54 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ o54(ViewGroup viewGroup, Serializable serializable, int i, byte b) {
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
                q54 q54Var = (q54) obj2;
                float[] fArr = (float[]) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                while (i < 3) {
                    q54Var.f[i] = am.U1(fArr[i], i == i2 ? 1.0f : 0.0f, floatValue);
                    i++;
                }
                q54Var.a();
                break;
            case 1:
                g05 g05Var = (g05) obj2;
                int[] iArr = (int[]) obj;
                int round = Math.round(((Float) valueAnimator.getAnimatedValue()).floatValue() * i2);
                int i3 = iArr[0];
                if (round != i3) {
                    g05Var.q1.scrollBy(0, round - i3);
                    iArr[0] = round;
                    break;
                }
                break;
            case 2:
                l46 l46Var = (l46) obj2;
                l46Var.k1.a = vo2.f(((Float) valueAnimator.getAnimatedValue()).floatValue(), ((Integer) obj).intValue(), i2);
                h46 h46Var = l46Var.C0;
                if (h46Var != null) {
                    h46Var.invalidate();
                    break;
                }
                break;
            case 3:
                m48 m48Var = (m48) obj2;
                m48Var.a1.a = vo2.f(((Float) valueAnimator.getAnimatedValue()).floatValue(), ((Integer) obj).intValue(), i2);
                h48 h48Var = m48Var.t0;
                if (h48Var != null) {
                    h48Var.invalidate();
                    break;
                }
                break;
            default:
                ((epa) obj2).e.U1.put(i2, (Float) valueAnimator.getAnimatedValue());
                ((hoa) obj).invalidate();
                break;
        }
    }

    public /* synthetic */ o54(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }
}
