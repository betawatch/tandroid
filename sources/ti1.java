// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class ti1 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public boolean b = false;
    public final /* synthetic */ nv7 c;

    public /* synthetic */ ti1(nv7 nv7Var, byte b) {
        this.a = b;
        this.c = nv7Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        nv7 nv7Var = this.c;
        switch (b) {
            case 0:
                ij1 ij1Var = (ij1) nv7Var;
                ij1Var.o0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ij1Var.n0.invalidate();
                if (!this.b && ij1Var.o0 > 0.5f) {
                    this.b = true;
                    break;
                }
                break;
            case 1:
                xc8 xc8Var = (xc8) nv7Var;
                xc8Var.Z = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xc8Var.Y.invalidate();
                if (!this.b && xc8Var.Z > 0.5f) {
                    this.b = true;
                    break;
                }
                break;
            case 2:
                ulb ulbVar = (ulb) nv7Var;
                ulbVar.F2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                elb elbVar = ulbVar.E2;
                if (elbVar != null) {
                    elbVar.invalidate();
                }
                if (!this.b && ulbVar.F2 > 0.5f) {
                    this.b = true;
                    break;
                }
                break;
            default:
                w0c w0cVar = (w0c) nv7Var;
                w0cVar.k2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                w0cVar.j2.invalidate();
                if (!this.b && w0cVar.k2 > 0.5f) {
                    this.b = true;
                    break;
                }
                break;
        }
    }
}
