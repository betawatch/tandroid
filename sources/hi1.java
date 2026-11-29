// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class hi1 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public boolean b = false;
    public final /* synthetic */ kp7 c;

    public /* synthetic */ hi1(kp7 kp7Var, byte b) {
        this.a = b;
        this.c = kp7Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        kp7 kp7Var = this.c;
        switch (b) {
            case 0:
                wi1 wi1Var = (wi1) kp7Var;
                wi1Var.o0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wi1Var.n0.invalidate();
                if (!this.b && wi1Var.o0 > 0.5f) {
                    this.b = true;
                    break;
                }
                break;
            case 1:
                p68 p68Var = (p68) kp7Var;
                p68Var.Z = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                p68Var.Y.invalidate();
                if (!this.b && p68Var.Z > 0.5f) {
                    this.b = true;
                    break;
                }
                break;
            case 2:
                seb sebVar = (seb) kp7Var;
                sebVar.F2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ceb cebVar = sebVar.E2;
                if (cebVar != null) {
                    cebVar.invalidate();
                }
                if (!this.b && sebVar.F2 > 0.5f) {
                    this.b = true;
                    break;
                }
                break;
            default:
                stb stbVar = (stb) kp7Var;
                stbVar.k2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                stbVar.j2.invalidate();
                if (!this.b && stbVar.k2 > 0.5f) {
                    this.b = true;
                    break;
                }
                break;
        }
    }
}
