// default package

import android.animation.ValueAnimator;
import android.view.ViewGroup;
import java.io.Serializable;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class j44 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ j44(bka bkaVar, int i, eja ejaVar) {
        this.a = (byte) 3;
        this.c = bkaVar;
        this.b = i;
        this.d = ejaVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        Object obj = this.d;
        int i = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                l44 l44Var = (l44) obj2;
                float[] fArr = (float[]) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                int i2 = 0;
                while (i2 < 3) {
                    l44Var.f[i2] = hm.R1(fArr[i2], i2 == i ? 1.0f : 0.0f, floatValue);
                    i2++;
                }
                l44Var.a();
                break;
            case 1:
                t06 t06Var = (t06) obj2;
                t06Var.A1.a = co2.f(((Float) valueAnimator.getAnimatedValue()).floatValue(), ((Integer) obj).intValue(), i);
                p06 p06Var = t06Var.S0;
                if (p06Var != null) {
                    p06Var.invalidate();
                    break;
                }
                break;
            case 2:
                mz7 mz7Var = (mz7) obj2;
                mz7Var.q1.a = co2.f(((Float) valueAnimator.getAnimatedValue()).floatValue(), ((Integer) obj).intValue(), i);
                iz7 iz7Var = mz7Var.J0;
                if (iz7Var != null) {
                    iz7Var.invalidate();
                    break;
                }
                break;
            default:
                ((bka) obj2).e.S1.put(i, (Float) valueAnimator.getAnimatedValue());
                ((eja) obj).invalidate();
                break;
        }
    }

    public /* synthetic */ j44(ViewGroup viewGroup, Serializable serializable, int i, byte b) {
        this.a = b;
        this.c = viewGroup;
        this.d = serializable;
        this.b = i;
    }
}
