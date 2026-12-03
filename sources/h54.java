// default package

import android.animation.ValueAnimator;
import android.view.ViewGroup;
import java.io.Serializable;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class h54 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ h54(uma umaVar, int i, xla xlaVar) {
        this.a = (byte) 3;
        this.c = umaVar;
        this.b = i;
        this.d = xlaVar;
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
                s26 s26Var = (s26) obj2;
                s26Var.E1.a = lo2.f(((Float) valueAnimator.getAnimatedValue()).floatValue(), ((Integer) obj).intValue(), i);
                o26 o26Var = s26Var.W0;
                if (o26Var != null) {
                    o26Var.invalidate();
                    break;
                }
                break;
            case 2:
                b28 b28Var = (b28) obj2;
                b28Var.u1.a = lo2.f(((Float) valueAnimator.getAnimatedValue()).floatValue(), ((Integer) obj).intValue(), i);
                x18 x18Var = b28Var.N0;
                if (x18Var != null) {
                    x18Var.invalidate();
                    break;
                }
                break;
            default:
                ((uma) obj2).e.S1.put(i, (Float) valueAnimator.getAnimatedValue());
                ((xla) obj).invalidate();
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
