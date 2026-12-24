// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class oo1 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yx1 b;
    public final /* synthetic */ fo1 c;

    public /* synthetic */ oo1(yx1 yx1Var, fo1 fo1Var, byte b) {
        this.a = b;
        this.b = yx1Var;
        this.c = fo1Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        fo1 fo1Var = this.c;
        yx1 yx1Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yx1Var.ia = cn.M(30.0f) * floatValue;
                yx1Var.T7();
                fo1Var.setAlpha(floatValue);
                break;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yx1Var.ia = cn.M(30.0f) * floatValue2;
                yx1Var.T7();
                yx1Var.V7();
                fo1Var.setAlpha(floatValue2);
                break;
        }
    }
}
