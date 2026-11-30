// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class al3 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cl3 b;

    public /* synthetic */ al3(cl3 cl3Var, byte b) {
        this.a = b;
        this.b = cl3Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        cl3 cl3Var = this.b;
        switch (b) {
            case 0:
                cl3Var.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                cl3Var.requestLayout();
                yt2 yt2Var = cl3Var.c;
                if (yt2Var != null) {
                    yt2Var.accept(Float.valueOf(cl3Var.a));
                    break;
                }
                break;
            default:
                cl3Var.getClass();
                cl3Var.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                cl3Var.requestLayout();
                yt2 yt2Var2 = cl3Var.c;
                if (yt2Var2 != null) {
                    yt2Var2.accept(Float.valueOf(cl3Var.a));
                    break;
                }
                break;
        }
    }
}
