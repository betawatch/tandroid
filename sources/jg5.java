// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class jg5 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lg5 b;

    public /* synthetic */ jg5(lg5 lg5Var, byte b) {
        this.a = b;
        this.b = lg5Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        bh1 bh1Var;
        pv pvVar;
        byte b = this.a;
        lg5 lg5Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                lg5Var.x = floatValue;
                lg5Var.e.setTranslationY(floatValue * pm.M(48.0f));
                lg5Var.e.setPadding(0, 0, 0, (int) (lg5Var.x * pm.M(48.0f)));
                break;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                lg5Var.I = floatValue2;
                lg5Var.n.setScaleX(pm.V1(0.95f, 1.0f, floatValue2));
                lg5Var.n.setScaleY(pm.V1(0.95f, 1.0f, lg5Var.I));
                mr1 mr1Var = lg5Var.f;
                if (mr1Var != null && (bh1Var = mr1Var.a) != null && (pvVar = bh1Var.e4) != null) {
                    pvVar.setScaleX(pm.V1(1.0f, 0.95f, lg5Var.I));
                    lg5Var.f.a.e4.setScaleY(pm.V1(1.0f, 0.95f, lg5Var.I));
                }
                lg5Var.h.setAlpha(lg5Var.I);
                break;
        }
    }
}
