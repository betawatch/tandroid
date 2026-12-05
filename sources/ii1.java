// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class ii1 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public boolean b = false;
    public final /* synthetic */ nt7 c;

    public /* synthetic */ ii1(nt7 nt7Var, byte b) {
        this.a = b;
        this.c = nt7Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        nt7 nt7Var = this.c;
        switch (b) {
            case 0:
                xi1 xi1Var = (xi1) nt7Var;
                xi1Var.o0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xi1Var.n0.invalidate();
                if (!this.b && xi1Var.o0 > 0.5f) {
                    this.b = true;
                    break;
                }
                break;
            case 1:
                pa8 pa8Var = (pa8) nt7Var;
                pa8Var.Z = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                pa8Var.Y.invalidate();
                if (!this.b && pa8Var.Z > 0.5f) {
                    this.b = true;
                    break;
                }
                break;
            case 2:
                bjb bjbVar = (bjb) nt7Var;
                bjbVar.F2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                lib libVar = bjbVar.E2;
                if (libVar != null) {
                    libVar.invalidate();
                }
                if (!this.b && bjbVar.F2 > 0.5f) {
                    this.b = true;
                    break;
                }
                break;
            default:
                cyb cybVar = (cyb) nt7Var;
                cybVar.k2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                cybVar.j2.invalidate();
                if (!this.b && cybVar.k2 > 0.5f) {
                    this.b = true;
                    break;
                }
                break;
        }
    }
}
