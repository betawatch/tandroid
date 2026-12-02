// default package

import android.animation.ValueAnimator;
import android.view.ViewGroup;
import java.io.Serializable;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class m44 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ m44(gma gmaVar, int i, jla jlaVar) {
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
                o44 o44Var = (o44) obj2;
                float[] fArr = (float[]) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                int i2 = 0;
                while (i2 < 3) {
                    o44Var.f[i2] = gl.S1(fArr[i2], i2 == i ? 1.0f : 0.0f, floatValue);
                    i2++;
                }
                o44Var.a();
                break;
            case 1:
                y16 y16Var = (y16) obj2;
                y16Var.A1.a = yn2.f(((Float) valueAnimator.getAnimatedValue()).floatValue(), ((Integer) obj).intValue(), i);
                u16 u16Var = y16Var.S0;
                if (u16Var != null) {
                    u16Var.invalidate();
                    break;
                }
                break;
            case 2:
                m18 m18Var = (m18) obj2;
                m18Var.q1.a = yn2.f(((Float) valueAnimator.getAnimatedValue()).floatValue(), ((Integer) obj).intValue(), i);
                i18 i18Var = m18Var.J0;
                if (i18Var != null) {
                    i18Var.invalidate();
                    break;
                }
                break;
            default:
                ((gma) obj2).e.S1.put(i, (Float) valueAnimator.getAnimatedValue());
                ((jla) obj).invalidate();
                break;
        }
    }

    public /* synthetic */ m44(ViewGroup viewGroup, Serializable serializable, int i, byte b) {
        this.a = b;
        this.c = viewGroup;
        this.d = serializable;
        this.b = i;
    }
}
