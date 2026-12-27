// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ll3 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vl3 b;

    public /* synthetic */ ll3(vl3 vl3Var, byte b) {
        this.a = b;
        this.b = vl3Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        vl3 vl3Var = this.b;
        switch (b) {
            case 0:
                vl3Var.Z3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vl3Var.invalidate();
                break;
            case 1:
                vl3Var.a4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vl3Var.invalidate();
                break;
            default:
                vl3Var.C4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vl3Var.invalidate();
                break;
        }
    }
}
