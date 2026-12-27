// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class fk1 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public boolean b = false;
    public final /* synthetic */ a38 c;

    public /* synthetic */ fk1(a38 a38Var, byte b) {
        this.a = b;
        this.c = a38Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        a38 a38Var = this.c;
        switch (b) {
            case 0:
                uk1 uk1Var = (uk1) a38Var;
                uk1Var.r0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                uk1Var.q0.invalidate();
                if (!this.b && uk1Var.r0 > 0.5f) {
                    this.b = true;
                    break;
                }
                break;
            case 1:
                yk8 yk8Var = (yk8) a38Var;
                yk8Var.c0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yk8Var.b0.invalidate();
                if (!this.b && yk8Var.c0 > 0.5f) {
                    this.b = true;
                    break;
                }
                break;
            case 2:
                lvb lvbVar = (lvb) a38Var;
                lvbVar.I2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wub wubVar = lvbVar.H2;
                if (wubVar != null) {
                    wubVar.invalidate();
                }
                if (!this.b && lvbVar.I2 > 0.5f) {
                    this.b = true;
                    break;
                }
                break;
            default:
                jud judVar = (jud) a38Var;
                judVar.n2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                judVar.m2.invalidate();
                if (!this.b && judVar.n2 > 0.5f) {
                    this.b = true;
                    break;
                }
                break;
        }
    }
}
