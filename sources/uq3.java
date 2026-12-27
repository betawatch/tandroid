// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class uq3 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wq3 b;

    public /* synthetic */ uq3(wq3 wq3Var, byte b) {
        this.a = b;
        this.b = wq3Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        wq3 wq3Var = this.b;
        switch (b) {
            case 0:
                wq3Var.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wq3Var.requestLayout();
                fy2 fy2Var = wq3Var.c;
                if (fy2Var != null) {
                    fy2Var.accept(Float.valueOf(wq3Var.a));
                    break;
                }
                break;
            default:
                wq3Var.getClass();
                wq3Var.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wq3Var.requestLayout();
                fy2 fy2Var2 = wq3Var.c;
                if (fy2Var2 != null) {
                    fy2Var2.accept(Float.valueOf(wq3Var.a));
                    break;
                }
                break;
        }
    }
}
