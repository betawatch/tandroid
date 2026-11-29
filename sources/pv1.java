// default package

import android.animation.ValueAnimator;
import android.view.View;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pv1 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qv1 b;

    public /* synthetic */ pv1(qv1 qv1Var, byte b) {
        this.a = b;
        this.b = qv1Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        qv1 qv1Var = this.b;
        switch (b) {
            case 0:
                qv1Var.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                View view = qv1Var.b.fragmentView;
                if (view != null) {
                    view.invalidate();
                    break;
                }
                break;
            case 1:
                qv1Var.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                View view2 = qv1Var.b.fragmentView;
                if (view2 != null) {
                    view2.invalidate();
                    break;
                }
                break;
            default:
                qv1Var.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                View view3 = qv1Var.b.fragmentView;
                if (view3 != null) {
                    view3.invalidate();
                    break;
                }
                break;
        }
    }
}
