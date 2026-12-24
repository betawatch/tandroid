// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sl3 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cm3 b;

    public /* synthetic */ sl3(cm3 cm3Var, byte b) {
        this.a = b;
        this.b = cm3Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        cm3 cm3Var = this.b;
        switch (b) {
            case 0:
                cm3Var.Y3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                cm3Var.invalidate();
                break;
            case 1:
                cm3Var.Z3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                cm3Var.invalidate();
                break;
            default:
                cm3Var.B4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                cm3Var.invalidate();
                break;
        }
    }
}
