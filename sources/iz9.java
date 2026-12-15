// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class iz9 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zz9 b;

    public /* synthetic */ iz9(zz9 zz9Var, byte b) {
        this.a = b;
        this.b = zz9Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        zz9 zz9Var = this.b;
        switch (b) {
            case 0:
                zz9Var.n(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 1:
                zz9Var.a(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 2:
                zz9Var.X = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zz9Var.f.requestLayout();
                break;
            default:
                zz9Var.x0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yua yuaVar = zz9Var.F;
                if (yuaVar.getTitleTextView() != null) {
                    yuaVar.getTitleTextView().invalidate();
                    break;
                }
                break;
        }
    }
}
