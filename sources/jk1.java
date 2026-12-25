// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class jk1 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public boolean b = false;
    public final /* synthetic */ r28 c;

    public /* synthetic */ jk1(r28 r28Var, byte b) {
        this.a = b;
        this.c = r28Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        r28 r28Var = this.c;
        switch (b) {
            case 0:
                yk1 yk1Var = (yk1) r28Var;
                yk1Var.r0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yk1Var.q0.invalidate();
                if (!this.b && yk1Var.r0 > 0.5f) {
                    this.b = true;
                    break;
                }
                break;
            case 1:
                ck8 ck8Var = (ck8) r28Var;
                ck8Var.c0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ck8Var.b0.invalidate();
                if (!this.b && ck8Var.c0 > 0.5f) {
                    this.b = true;
                    break;
                }
                break;
            case 2:
                uub uubVar = (uub) r28Var;
                uubVar.I2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                eub eubVar = uubVar.H2;
                if (eubVar != null) {
                    eubVar.invalidate();
                }
                if (!this.b && uubVar.I2 > 0.5f) {
                    this.b = true;
                    break;
                }
                break;
            default:
                y9c y9cVar = (y9c) r28Var;
                y9cVar.n2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                y9cVar.m2.invalidate();
                if (!this.b && y9cVar.n2 > 0.5f) {
                    this.b = true;
                    break;
                }
                break;
        }
    }
}
