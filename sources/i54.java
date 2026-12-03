// default package

import android.animation.ValueAnimator;
import android.view.ViewGroup;
import java.io.Serializable;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class i54 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ i54(wma wmaVar, int i, zla zlaVar) {
        this.a = (byte) 3;
        this.c = wmaVar;
        this.b = i;
        this.d = zlaVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        Object obj = this.d;
        int i = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                k54 k54Var = (k54) obj2;
                float[] fArr = (float[]) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                int i2 = 0;
                while (i2 < 3) {
                    k54Var.f[i2] = pl.T1(fArr[i2], i2 == i ? 1.0f : 0.0f, floatValue);
                    i2++;
                }
                k54Var.a();
                break;
            case 1:
                u26 u26Var = (u26) obj2;
                u26Var.E1.a = mo2.f(((Float) valueAnimator.getAnimatedValue()).floatValue(), ((Integer) obj).intValue(), i);
                q26 q26Var = u26Var.W0;
                if (q26Var != null) {
                    q26Var.invalidate();
                    break;
                }
                break;
            case 2:
                c28 c28Var = (c28) obj2;
                c28Var.u1.a = mo2.f(((Float) valueAnimator.getAnimatedValue()).floatValue(), ((Integer) obj).intValue(), i);
                y18 y18Var = c28Var.N0;
                if (y18Var != null) {
                    y18Var.invalidate();
                    break;
                }
                break;
            default:
                ((wma) obj2).e.U1.put(i, (Float) valueAnimator.getAnimatedValue());
                ((zla) obj).invalidate();
                break;
        }
    }

    public /* synthetic */ i54(ViewGroup viewGroup, Serializable serializable, int i, byte b) {
        this.a = b;
        this.c = viewGroup;
        this.d = serializable;
        this.b = i;
    }
}
