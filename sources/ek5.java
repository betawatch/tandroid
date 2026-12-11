// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class ek5 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gk5 b;

    public /* synthetic */ ek5(gk5 gk5Var, byte b) {
        this.a = b;
        this.b = gk5Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        ow1 ow1Var;
        bv bvVar;
        byte b = this.a;
        gk5 gk5Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gk5Var.x = floatValue;
                gk5Var.e.setTranslationY(floatValue * am.M(48.0f));
                gk5Var.e.setPadding(0, 0, 0, (int) (gk5Var.x * am.M(48.0f)));
                break;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gk5Var.F = floatValue2;
                gk5Var.n.setScaleX(am.U1(0.95f, 1.0f, floatValue2));
                gk5Var.n.setScaleY(am.U1(0.95f, 1.0f, gk5Var.F));
                ss1 ss1Var = gk5Var.f;
                if (ss1Var != null && (ow1Var = ss1Var.a) != null && (bvVar = ow1Var.a4) != null) {
                    bvVar.setScaleX(am.U1(1.0f, 0.95f, gk5Var.F));
                    gk5Var.f.a.a4.setScaleY(am.U1(1.0f, 0.95f, gk5Var.F));
                }
                gk5Var.h.setAlpha(gk5Var.F);
                break;
        }
    }
}
