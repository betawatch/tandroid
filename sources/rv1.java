// default package

import android.animation.ValueAnimator;
import android.view.View;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rv1 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sv1 b;

    public /* synthetic */ rv1(sv1 sv1Var, byte b) {
        this.a = b;
        this.b = sv1Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        sv1 sv1Var = this.b;
        switch (b) {
            case 0:
                sv1Var.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                View view = sv1Var.b.fragmentView;
                if (view != null) {
                    view.invalidate();
                    break;
                }
                break;
            case 1:
                sv1Var.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                View view2 = sv1Var.b.fragmentView;
                if (view2 != null) {
                    view2.invalidate();
                    break;
                }
                break;
            default:
                sv1Var.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                View view3 = sv1Var.b.fragmentView;
                if (view3 != null) {
                    view3.invalidate();
                    break;
                }
                break;
        }
    }
}
