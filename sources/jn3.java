// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jn3 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ln3 b;

    public /* synthetic */ jn3(ln3 ln3Var, byte b) {
        this.a = b;
        this.b = ln3Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ln3 ln3Var = this.b;
        switch (b) {
            case 0:
                ln3Var.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ln3Var.requestLayout();
                fw2 fw2Var = ln3Var.c;
                if (fw2Var != null) {
                    fw2Var.accept(Float.valueOf(ln3Var.a));
                    break;
                }
                break;
            default:
                ln3Var.getClass();
                ln3Var.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ln3Var.requestLayout();
                fw2 fw2Var2 = ln3Var.c;
                if (fw2Var2 != null) {
                    fw2Var2.accept(Float.valueOf(ln3Var.a));
                    break;
                }
                break;
        }
    }
}
