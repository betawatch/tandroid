// default package

import android.animation.ValueAnimator;
import android.view.View;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gx1 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hx1 b;

    public /* synthetic */ gx1(hx1 hx1Var, byte b) {
        this.a = b;
        this.b = hx1Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        hx1 hx1Var = this.b;
        switch (b) {
            case 0:
                hx1Var.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                View view = hx1Var.b.fragmentView;
                if (view != null) {
                    view.invalidate();
                    break;
                }
                break;
            case 1:
                hx1Var.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                View view2 = hx1Var.b.fragmentView;
                if (view2 != null) {
                    view2.invalidate();
                    break;
                }
                break;
            default:
                hx1Var.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                View view3 = hx1Var.b.fragmentView;
                if (view3 != null) {
                    view3.invalidate();
                    break;
                }
                break;
        }
    }
}
