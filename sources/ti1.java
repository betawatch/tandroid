// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class ti1 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public boolean b = false;
    public final /* synthetic */ qv7 c;

    public /* synthetic */ ti1(qv7 qv7Var, byte b) {
        this.a = b;
        this.c = qv7Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        qv7 qv7Var = this.c;
        switch (b) {
            case 0:
                ij1 ij1Var = (ij1) qv7Var;
                ij1Var.o0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ij1Var.n0.invalidate();
                if (!this.b && ij1Var.o0 > 0.5f) {
                    this.b = true;
                    break;
                }
                break;
            case 1:
                ad8 ad8Var = (ad8) qv7Var;
                ad8Var.Z = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ad8Var.Y.invalidate();
                if (!this.b && ad8Var.Z > 0.5f) {
                    this.b = true;
                    break;
                }
                break;
            case 2:
                zlb zlbVar = (zlb) qv7Var;
                zlbVar.F2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                jlb jlbVar = zlbVar.E2;
                if (jlbVar != null) {
                    jlbVar.invalidate();
                }
                if (!this.b && zlbVar.F2 > 0.5f) {
                    this.b = true;
                    break;
                }
                break;
            default:
                a1c a1cVar = (a1c) qv7Var;
                a1cVar.k2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                a1cVar.j2.invalidate();
                if (!this.b && a1cVar.k2 > 0.5f) {
                    this.b = true;
                    break;
                }
                break;
        }
    }
}
