// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class dr5 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fr5 b;

    public /* synthetic */ dr5(fr5 fr5Var, byte b) {
        this.a = b;
        this.b = fr5Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        gy1 gy1Var;
        ew ewVar;
        byte b = this.a;
        fr5 fr5Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                fr5Var.x = floatValue;
                fr5Var.e.setTranslationY(floatValue * cn.M(48.0f));
                fr5Var.e.setPadding(0, 0, 0, (int) (fr5Var.x * cn.M(48.0f)));
                break;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                fr5Var.I = floatValue2;
                fr5Var.n.setScaleX(cn.V1(0.95f, 1.0f, floatValue2));
                fr5Var.n.setScaleY(cn.V1(0.95f, 1.0f, fr5Var.I));
                hu1 hu1Var = fr5Var.f;
                if (hu1Var != null && (gy1Var = hu1Var.a) != null && (ewVar = gy1Var.e4) != null) {
                    ewVar.setScaleX(cn.V1(1.0f, 0.95f, fr5Var.I));
                    fr5Var.f.a.e4.setScaleY(cn.V1(1.0f, 0.95f, fr5Var.I));
                }
                fr5Var.h.setAlpha(fr5Var.I);
                break;
        }
    }
}
