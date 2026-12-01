// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class sh5 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uh5 b;

    public /* synthetic */ sh5(uh5 uh5Var, byte b) {
        this.a = b;
        this.b = uh5Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        vv1 vv1Var;
        eu euVar;
        byte b = this.a;
        uh5 uh5Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                uh5Var.x = floatValue;
                uh5Var.e.setTranslationY(floatValue * gl.M(48.0f));
                uh5Var.e.setPadding(0, 0, 0, (int) (uh5Var.x * gl.M(48.0f)));
                break;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                uh5Var.F = floatValue2;
                uh5Var.n.setScaleX(gl.S1(0.95f, 1.0f, floatValue2));
                uh5Var.n.setScaleY(gl.S1(0.95f, 1.0f, uh5Var.F));
                wr1 wr1Var = uh5Var.f;
                if (wr1Var != null && (vv1Var = wr1Var.a) != null && (euVar = vv1Var.a4) != null) {
                    euVar.setScaleX(gl.S1(1.0f, 0.95f, uh5Var.F));
                    uh5Var.f.a.a4.setScaleY(gl.S1(1.0f, 0.95f, uh5Var.F));
                }
                uh5Var.h.setAlpha(uh5Var.F);
                break;
        }
    }
}
