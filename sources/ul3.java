// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ul3 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wl3 b;

    public /* synthetic */ ul3(wl3 wl3Var, byte b) {
        this.a = b;
        this.b = wl3Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        wl3 wl3Var = this.b;
        switch (b) {
            case 0:
                wl3Var.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wl3Var.requestLayout();
                su2 su2Var = wl3Var.c;
                if (su2Var != null) {
                    su2Var.accept(Float.valueOf(wl3Var.a));
                    break;
                }
                break;
            default:
                wl3Var.getClass();
                wl3Var.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wl3Var.requestLayout();
                su2 su2Var2 = wl3Var.c;
                if (su2Var2 != null) {
                    su2Var2.accept(Float.valueOf(wl3Var.a));
                    break;
                }
                break;
        }
    }
}
