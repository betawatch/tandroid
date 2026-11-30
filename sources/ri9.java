// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ri9 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gj9 b;

    public /* synthetic */ ri9(gj9 gj9Var, byte b) {
        this.a = b;
        this.b = gj9Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        gj9 gj9Var = this.b;
        switch (b) {
            case 0:
                gj9Var.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gj9Var.z0();
                gj9Var.Q.setTranslationX(gl.V1(gj9Var.J, gj9Var.H[0] - gj9Var.I[0], 0));
                gj9Var.Q.setTranslationY(gl.V1(gj9Var.J, gj9Var.H[1] - gj9Var.I[1], 0));
                gj9Var.P.invalidate();
                break;
            default:
                gj9Var.R0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gj9Var.a0();
                break;
        }
    }
}
