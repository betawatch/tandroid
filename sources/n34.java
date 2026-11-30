// default package

import android.animation.ValueAnimator;
import android.view.ViewGroup;
import java.io.Serializable;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class n34 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ n34(uja ujaVar, int i, xia xiaVar) {
        this.a = (byte) 3;
        this.c = ujaVar;
        this.b = i;
        this.d = xiaVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        Object obj = this.d;
        int i = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                p34 p34Var = (p34) obj2;
                float[] fArr = (float[]) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                int i2 = 0;
                while (i2 < 3) {
                    p34Var.f[i2] = gl.S1(fArr[i2], i2 == i ? 1.0f : 0.0f, floatValue);
                    i2++;
                }
                p34Var.a();
                break;
            case 1:
                yz5 yz5Var = (yz5) obj2;
                yz5Var.u1.a = en2.f(((Float) valueAnimator.getAnimatedValue()).floatValue(), ((Integer) obj).intValue(), i);
                uz5 uz5Var = yz5Var.M0;
                if (uz5Var != null) {
                    uz5Var.invalidate();
                    break;
                }
                break;
            case 2:
                az7 az7Var = (az7) obj2;
                az7Var.k1.a = en2.f(((Float) valueAnimator.getAnimatedValue()).floatValue(), ((Integer) obj).intValue(), i);
                wy7 wy7Var = az7Var.D0;
                if (wy7Var != null) {
                    wy7Var.invalidate();
                    break;
                }
                break;
            default:
                ((uja) obj2).e.S1.put(i, (Float) valueAnimator.getAnimatedValue());
                ((xia) obj).invalidate();
                break;
        }
    }

    public /* synthetic */ n34(ViewGroup viewGroup, Serializable serializable, int i, byte b) {
        this.a = b;
        this.c = viewGroup;
        this.d = serializable;
        this.b = i;
    }
}
