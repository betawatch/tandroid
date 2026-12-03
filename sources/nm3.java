// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nm3 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pm3 b;

    public /* synthetic */ nm3(pm3 pm3Var, byte b) {
        this.a = b;
        this.b = pm3Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        pm3 pm3Var = this.b;
        switch (b) {
            case 0:
                pm3Var.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                pm3Var.requestLayout();
                lv2 lv2Var = pm3Var.c;
                if (lv2Var != null) {
                    lv2Var.accept(Float.valueOf(pm3Var.a));
                    break;
                }
                break;
            default:
                pm3Var.getClass();
                pm3Var.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                pm3Var.requestLayout();
                lv2 lv2Var2 = pm3Var.c;
                if (lv2Var2 != null) {
                    lv2Var2.accept(Float.valueOf(pm3Var.a));
                    break;
                }
                break;
        }
    }
}
