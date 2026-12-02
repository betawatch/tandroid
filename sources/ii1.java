// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class ii1 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public boolean b = false;
    public final /* synthetic */ as7 c;

    public /* synthetic */ ii1(as7 as7Var, byte b) {
        this.a = b;
        this.c = as7Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        as7 as7Var = this.c;
        switch (b) {
            case 0:
                xi1 xi1Var = (xi1) as7Var;
                xi1Var.o0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xi1Var.n0.invalidate();
                if (!this.b && xi1Var.o0 > 0.5f) {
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
                nwb nwbVar = (nwb) as7Var;
                nwbVar.k2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nwbVar.j2.invalidate();
                if (!this.b && nwbVar.k2 > 0.5f) {
                    this.b = true;
                    break;
                }
                break;
        }
    }
}
