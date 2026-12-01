// default package

import android.animation.ValueAnimator;
import android.view.ViewGroup;
import java.io.Serializable;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class n44 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ n44(gma gmaVar, int i, jla jlaVar) {
        this.a = (byte) 3;
        this.c = gmaVar;
        this.b = i;
        this.d = jlaVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        Object obj = this.d;
        int i = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                p44 p44Var = (p44) obj2;
                float[] fArr = (float[]) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                int i2 = 0;
                while (i2 < 3) {
                    p44Var.f[i2] = gl.S1(fArr[i2], i2 == i ? 1.0f : 0.0f, floatValue);
                    i2++;
                }
                p44Var.a();
                break;
            case 1:
                z16 z16Var = (z16) obj2;
                z16Var.A1.a = yn2.f(((Float) valueAnimator.getAnimatedValue()).floatValue(), ((Integer) obj).intValue(), i);
                v16 v16Var = z16Var.S0;
                if (v16Var != null) {
                    v16Var.invalidate();
                    break;
                }
                break;
            case 2:
                l18 l18Var = (l18) obj2;
                l18Var.q1.a = yn2.f(((Float) valueAnimator.getAnimatedValue()).floatValue(), ((Integer) obj).intValue(), i);
                h18 h18Var = l18Var.J0;
                if (h18Var != null) {
                    h18Var.invalidate();
                    break;
                }
                break;
            default:
                ((gma) obj2).e.S1.put(i, (Float) valueAnimator.getAnimatedValue());
                ((jla) obj).invalidate();
                break;
        }
    }

    public /* synthetic */ n44(ViewGroup viewGroup, Serializable serializable, int i, byte b) {
        this.a = b;
        this.c = viewGroup;
        this.d = serializable;
        this.b = i;
    }
}
