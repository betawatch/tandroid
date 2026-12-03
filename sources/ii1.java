// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class ii1 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public boolean b = false;
    public final /* synthetic */ zr7 c;

    public /* synthetic */ ii1(zr7 zr7Var, byte b) {
        this.a = b;
        this.c = zr7Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        zr7 zr7Var = this.c;
        switch (b) {
            case 0:
                xi1 xi1Var = (xi1) zr7Var;
                xi1Var.o0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xi1Var.n0.invalidate();
                if (!this.b && xi1Var.o0 > 0.5f) {
                    this.b = true;
                    break;
                }
                break;
            case 1:
                g98 g98Var = (g98) zr7Var;
                g98Var.Z = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                g98Var.Y.invalidate();
                if (!this.b && g98Var.Z > 0.5f) {
                    this.b = true;
                    break;
                }
                break;
            case 2:
                nhb nhbVar = (nhb) zr7Var;
                nhbVar.F2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xgb xgbVar = nhbVar.E2;
                if (xgbVar != null) {
                    xgbVar.invalidate();
                }
                if (!this.b && nhbVar.F2 > 0.5f) {
                    this.b = true;
                    break;
                }
                break;
            default:
                mwb mwbVar = (mwb) zr7Var;
                mwbVar.k2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mwbVar.j2.invalidate();
                if (!this.b && mwbVar.k2 > 0.5f) {
                    this.b = true;
                    break;
                }
                break;
        }
    }
}
