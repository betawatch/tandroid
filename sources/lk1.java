// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class lk1 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public boolean b = false;
    public final /* synthetic */ f38 c;

    public /* synthetic */ lk1(f38 f38Var, byte b) {
        this.a = b;
        this.c = f38Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        f38 f38Var = this.c;
        switch (b) {
            case 0:
                al1 al1Var = (al1) f38Var;
                al1Var.r0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                al1Var.q0.invalidate();
                if (!this.b && al1Var.r0 > 0.5f) {
                    this.b = true;
                    break;
                }
                break;
            case 1:
                dl8 dl8Var = (dl8) f38Var;
                dl8Var.c0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                dl8Var.b0.invalidate();
                if (!this.b && dl8Var.c0 > 0.5f) {
                    this.b = true;
                    break;
                }
                break;
            case 2:
                svb svbVar = (svb) f38Var;
                svbVar.I2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                dvb dvbVar = svbVar.H2;
                if (dvbVar != null) {
                    dvbVar.invalidate();
                }
                if (!this.b && svbVar.I2 > 0.5f) {
                    this.b = true;
                    break;
                }
                break;
            default:
                hbc hbcVar = (hbc) f38Var;
                hbcVar.n2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hbcVar.m2.invalidate();
                if (!this.b && hbcVar.n2 > 0.5f) {
                    this.b = true;
                    break;
                }
                break;
        }
    }
}
