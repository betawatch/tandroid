// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cr3 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ er3 b;

    public /* synthetic */ cr3(er3 er3Var, byte b) {
        this.a = b;
        this.b = er3Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        er3 er3Var = this.b;
        switch (b) {
            case 0:
                er3Var.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                er3Var.requestLayout();
                oy2 oy2Var = er3Var.c;
                if (oy2Var != null) {
                    oy2Var.accept(Float.valueOf(er3Var.a));
                    break;
                }
                break;
            default:
                er3Var.getClass();
                er3Var.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                er3Var.requestLayout();
                oy2 oy2Var2 = er3Var.c;
                if (oy2Var2 != null) {
                    oy2Var2.accept(Float.valueOf(er3Var.a));
                    break;
                }
                break;
        }
    }
}
