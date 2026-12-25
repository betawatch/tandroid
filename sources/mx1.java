// default package

import android.animation.ValueAnimator;
import android.view.View;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class mx1 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nx1 b;

    public /* synthetic */ mx1(nx1 nx1Var, byte b) {
        this.a = b;
        this.b = nx1Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        nx1 nx1Var = this.b;
        switch (b) {
            case 0:
                nx1Var.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                View view = nx1Var.b.fragmentView;
                if (view != null) {
                    view.invalidate();
                    break;
                }
                break;
            case 1:
                nx1Var.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                View view2 = nx1Var.b.fragmentView;
                if (view2 != null) {
                    view2.invalidate();
                    break;
                }
                break;
            default:
                nx1Var.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                View view3 = nx1Var.b.fragmentView;
                if (view3 != null) {
                    view3.invalidate();
                    break;
                }
                break;
        }
    }
}
