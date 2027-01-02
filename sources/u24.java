// default package

import android.animation.ValueAnimator;
import android.view.ViewGroup;
import java.io.Serializable;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class u24 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ u24(ViewGroup viewGroup, Serializable serializable, int i, byte b) {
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
                w24 w24Var = (w24) obj2;
                float[] fArr = (float[]) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                while (i < 3) {
                    w24Var.f[i] = pm.V1(fArr[i], i == i2 ? 1.0f : 0.0f, floatValue);
                    i++;
                }
                w24Var.a();
                break;
            case 1:
                sx4 sx4Var = (sx4) obj2;
                int[] iArr = (int[]) obj;
                int round = Math.round(((Float) valueAnimator.getAnimatedValue()).floatValue() * i2);
                int i3 = iArr[0];
                if (round != i3) {
                    sx4Var.q1.scrollBy(0, round - i3);
                    iArr[0] = round;
                    break;
                }
                break;
            case 2:
                g06 g06Var = (g06) obj2;
                g06Var.p1.a = im2.f(((Float) valueAnimator.getAnimatedValue()).floatValue(), ((Integer) obj).intValue(), i2);
                c06 c06Var = g06Var.G0;
                if (c06Var != null) {
                    c06Var.invalidate();
                    break;
                }
                break;
            case 3:
                q08 q08Var = (q08) obj2;
                q08Var.g1.a = im2.f(((Float) valueAnimator.getAnimatedValue()).floatValue(), ((Integer) obj).intValue(), i2);
                zz7 zz7Var = q08Var.x0;
                if (zz7Var != null) {
                    zz7Var.invalidate();
                    break;
                }
                break;
            default:
                ((sfa) obj2).e.F1.put(i2, (Float) valueAnimator.getAnimatedValue());
                ((ifa) obj).invalidate();
                break;
        }
    }

    public /* synthetic */ u24(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }
}
