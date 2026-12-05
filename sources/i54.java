// default package

import android.animation.ValueAnimator;
import android.view.ViewGroup;
import java.io.Serializable;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class i54 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ i54(eoa eoaVar, int i, hna hnaVar) {
        this.a = (byte) 3;
        this.c = eoaVar;
        this.b = i;
        this.d = hnaVar;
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
                d36 d36Var = (d36) obj2;
                d36Var.E1.a = mo2.f(((Float) valueAnimator.getAnimatedValue()).floatValue(), ((Integer) obj).intValue(), i);
                z26 z26Var = d36Var.W0;
                if (z26Var != null) {
                    z26Var.invalidate();
                    break;
                }
                break;
            case 2:
                j38 j38Var = (j38) obj2;
                j38Var.u1.a = mo2.f(((Float) valueAnimator.getAnimatedValue()).floatValue(), ((Integer) obj).intValue(), i);
                f38 f38Var = j38Var.N0;
                if (f38Var != null) {
                    f38Var.invalidate();
                    break;
                }
                break;
            default:
                ((eoa) obj2).e.U1.put(i, (Float) valueAnimator.getAnimatedValue());
                ((hna) obj).invalidate();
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
