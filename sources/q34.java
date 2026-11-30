// default package

import android.animation.ValueAnimator;
import android.view.ViewGroup;
import java.io.Serializable;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class q34 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ q34(ala alaVar, int i, dka dkaVar) {
        this.a = (byte) 3;
        this.c = alaVar;
        this.b = i;
        this.d = dkaVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        Object obj = this.d;
        int i = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                s34 s34Var = (s34) obj2;
                float[] fArr = (float[]) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                int i2 = 0;
                while (i2 < 3) {
                    s34Var.f[i2] = hl.S1(fArr[i2], i2 == i ? 1.0f : 0.0f, floatValue);
                    i2++;
                }
                s34Var.a();
                break;
            case 1:
                b16 b16Var = (b16) obj2;
                b16Var.A1.a = fn2.f(((Float) valueAnimator.getAnimatedValue()).floatValue(), ((Integer) obj).intValue(), i);
                x06 x06Var = b16Var.S0;
                if (x06Var != null) {
                    x06Var.invalidate();
                    break;
                }
                break;
            case 2:
                h08 h08Var = (h08) obj2;
                h08Var.q1.a = fn2.f(((Float) valueAnimator.getAnimatedValue()).floatValue(), ((Integer) obj).intValue(), i);
                d08 d08Var = h08Var.J0;
                if (d08Var != null) {
                    d08Var.invalidate();
                    break;
                }
                break;
            default:
                ((ala) obj2).e.S1.put(i, (Float) valueAnimator.getAnimatedValue());
                ((dka) obj).invalidate();
                break;
        }
    }

    public /* synthetic */ q34(ViewGroup viewGroup, Serializable serializable, int i, byte b) {
        this.a = b;
        this.c = viewGroup;
        this.d = serializable;
        this.b = i;
    }
}
