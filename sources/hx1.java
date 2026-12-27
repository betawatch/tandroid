// default package

import android.animation.ValueAnimator;
import android.view.View;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hx1 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ix1 b;

    public /* synthetic */ hx1(ix1 ix1Var, byte b) {
        this.a = b;
        this.b = ix1Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ix1 ix1Var = this.b;
        switch (b) {
            case 0:
                ix1Var.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                View view = ix1Var.b.fragmentView;
                if (view != null) {
                    view.invalidate();
                    break;
                }
                break;
            case 1:
                ix1Var.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                View view2 = ix1Var.b.fragmentView;
                if (view2 != null) {
                    view2.invalidate();
                    break;
                }
                break;
            default:
                ix1Var.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                View view3 = ix1Var.b.fragmentView;
                if (view3 != null) {
                    view3.invalidate();
                    break;
                }
                break;
        }
    }
}
