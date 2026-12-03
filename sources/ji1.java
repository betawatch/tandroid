// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class ji1 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public boolean b = false;
    public final /* synthetic */ as7 c;

    public /* synthetic */ ji1(as7 as7Var, byte b) {
        this.a = b;
        this.c = as7Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        as7 as7Var = this.c;
        switch (b) {
            case 0:
                yi1 yi1Var = (yi1) as7Var;
                yi1Var.o0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yi1Var.n0.invalidate();
                if (!this.b && yi1Var.o0 > 0.5f) {
                    this.b = true;
                    break;
                }
                break;
            case 1:
                h98 h98Var = (h98) as7Var;
                h98Var.Z = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                h98Var.Y.invalidate();
                if (!this.b && h98Var.Z > 0.5f) {
                    this.b = true;
                    break;
                }
                break;
            case 2:
                ohb ohbVar = (ohb) as7Var;
                ohbVar.F2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ygb ygbVar = ohbVar.E2;
                if (ygbVar != null) {
                    ygbVar.invalidate();
                }
                if (!this.b && ohbVar.F2 > 0.5f) {
                    this.b = true;
                    break;
                }
                break;
            default:
                mwb mwbVar = (mwb) as7Var;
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
