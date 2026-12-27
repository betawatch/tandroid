// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class ek1 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public boolean b = false;
    public final /* synthetic */ m28 c;

    public /* synthetic */ ek1(m28 m28Var, byte b) {
        this.a = b;
        this.c = m28Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        m28 m28Var = this.c;
        switch (b) {
            case 0:
                tk1 tk1Var = (tk1) m28Var;
                tk1Var.r0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                tk1Var.q0.invalidate();
                if (!this.b && tk1Var.r0 > 0.5f) {
                    this.b = true;
                    break;
                }
                break;
            case 1:
                xj8 xj8Var = (xj8) m28Var;
                xj8Var.c0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xj8Var.b0.invalidate();
                if (!this.b && xj8Var.c0 > 0.5f) {
                    this.b = true;
                    break;
                }
                break;
            case 2:
                nub nubVar = (nub) m28Var;
                nubVar.I2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xtb xtbVar = nubVar.H2;
                if (xtbVar != null) {
                    xtbVar.invalidate();
                }
                if (!this.b && nubVar.I2 > 0.5f) {
                    this.b = true;
                    break;
                }
                break;
            default:
                atd atdVar = (atd) m28Var;
                atdVar.n2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                atdVar.m2.invalidate();
                if (!this.b && atdVar.n2 > 0.5f) {
                    this.b = true;
                    break;
                }
                break;
        }
    }
}
