// default package

import android.animation.ValueAnimator;
import android.view.View;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ev1 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fv1 b;

    public /* synthetic */ ev1(fv1 fv1Var, byte b) {
        this.a = b;
        this.b = fv1Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        fv1 fv1Var = this.b;
        switch (b) {
            case 0:
                fv1Var.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                View view = fv1Var.b.fragmentView;
                if (view != null) {
                    view.invalidate();
                    break;
                }
                break;
            case 1:
                fv1Var.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                View view2 = fv1Var.b.fragmentView;
                if (view2 != null) {
                    view2.invalidate();
                    break;
                }
                break;
            default:
                fv1Var.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                View view3 = fv1Var.b.fragmentView;
                if (view3 != null) {
                    view3.invalidate();
                    break;
                }
                break;
        }
    }
}
