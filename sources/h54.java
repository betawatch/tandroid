// default package

import android.animation.ValueAnimator;
import android.view.ViewGroup;
import java.io.Serializable;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class h54 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ h54(vma vmaVar, int i, yla ylaVar) {
        this.a = (byte) 3;
        this.c = vmaVar;
        this.b = i;
        this.d = ylaVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        Object obj = this.d;
        int i = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                j54 j54Var = (j54) obj2;
                float[] fArr = (float[]) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                int i2 = 0;
                while (i2 < 3) {
                    j54Var.f[i2] = ol.S1(fArr[i2], i2 == i ? 1.0f : 0.0f, floatValue);
                    i2++;
                }
                j54Var.a();
                break;
            case 1:
                t26 t26Var = (t26) obj2;
                t26Var.E1.a = lo2.f(((Float) valueAnimator.getAnimatedValue()).floatValue(), ((Integer) obj).intValue(), i);
                p26 p26Var = t26Var.W0;
                if (p26Var != null) {
                    p26Var.invalidate();
                    break;
                }
                break;
            case 2:
                c28 c28Var = (c28) obj2;
                c28Var.u1.a = lo2.f(((Float) valueAnimator.getAnimatedValue()).floatValue(), ((Integer) obj).intValue(), i);
                y18 y18Var = c28Var.N0;
                if (y18Var != null) {
                    y18Var.invalidate();
                    break;
                }
                break;
            default:
                ((vma) obj2).e.S1.put(i, (Float) valueAnimator.getAnimatedValue());
                ((yla) obj).invalidate();
                break;
        }
    }

    public /* synthetic */ h54(ViewGroup viewGroup, Serializable serializable, int i, byte b) {
        this.a = b;
        this.c = viewGroup;
        this.d = serializable;
        this.b = i;
    }
}
