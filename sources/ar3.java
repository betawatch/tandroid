// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class ar3 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cr3 b;

    public /* synthetic */ ar3(cr3 cr3Var, byte b) {
        this.a = b;
        this.b = cr3Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        cr3 cr3Var = this.b;
        switch (b) {
            case 0:
                cr3Var.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                cr3Var.requestLayout();
                my2 my2Var = cr3Var.c;
                if (my2Var != null) {
                    my2Var.accept(Float.valueOf(cr3Var.a));
                    break;
                }
                break;
            default:
                cr3Var.getClass();
                cr3Var.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                cr3Var.requestLayout();
                my2 my2Var2 = cr3Var.c;
                if (my2Var2 != null) {
                    my2Var2.accept(Float.valueOf(cr3Var.a));
                    break;
                }
                break;
        }
    }
}
