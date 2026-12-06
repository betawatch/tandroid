// default package

import android.animation.ValueAnimator;
import android.view.ViewGroup;
import java.io.Serializable;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class m54 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ m54(qoa qoaVar, int i, tna tnaVar) {
        this.a = (byte) 3;
        this.c = qoaVar;
        this.b = i;
        this.d = tnaVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        Object obj = this.d;
        int i = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                o54 o54Var = (o54) obj2;
                float[] fArr = (float[]) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                int i2 = 0;
                while (i2 < 3) {
                    o54Var.f[i2] = ul.T1(fArr[i2], i2 == i ? 1.0f : 0.0f, floatValue);
                    i2++;
                }
                o54Var.a();
                break;
            case 1:
                i36 i36Var = (i36) obj2;
                i36Var.k1.a = qo2.f(((Float) valueAnimator.getAnimatedValue()).floatValue(), ((Integer) obj).intValue(), i);
                e36 e36Var = i36Var.C0;
                if (e36Var != null) {
                    e36Var.invalidate();
                    break;
                }
                break;
            case 2:
                q38 q38Var = (q38) obj2;
                q38Var.a1.a = qo2.f(((Float) valueAnimator.getAnimatedValue()).floatValue(), ((Integer) obj).intValue(), i);
                m38 m38Var = q38Var.t0;
                if (m38Var != null) {
                    m38Var.invalidate();
                    break;
                }
                break;
            default:
                ((qoa) obj2).e.U1.put(i, (Float) valueAnimator.getAnimatedValue());
                ((tna) obj).invalidate();
                break;
        }
    }

    public /* synthetic */ m54(ViewGroup viewGroup, Serializable serializable, int i, byte b) {
        this.a = b;
        this.c = viewGroup;
        this.d = serializable;
        this.b = i;
    }
}
