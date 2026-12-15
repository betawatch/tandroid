// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ca6 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fa6 b;
    public final /* synthetic */ ea6 c;

    public /* synthetic */ ca6(fa6 fa6Var, ea6 ea6Var, byte b) {
        this.a = b;
        this.b = fa6Var;
        this.c = ea6Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ea6 ea6Var = this.c;
        fa6 fa6Var = this.b;
        switch (b) {
            case 0:
                ea6Var.c = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                fa6Var.invalidate();
                break;
            default:
                fa6Var.getClass();
                ea6Var.c = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                fa6Var.invalidate();
                break;
        }
    }
}
