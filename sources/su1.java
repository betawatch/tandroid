// default package

import android.animation.ValueAnimator;
import android.view.View;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class su1 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tu1 b;

    public /* synthetic */ su1(tu1 tu1Var, byte b) {
        this.a = b;
        this.b = tu1Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        tu1 tu1Var = this.b;
        switch (b) {
            case 0:
                tu1Var.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                View view = tu1Var.b.fragmentView;
                if (view != null) {
                    view.invalidate();
                    break;
                }
                break;
            case 1:
                tu1Var.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                View view2 = tu1Var.b.fragmentView;
                if (view2 != null) {
                    view2.invalidate();
                    break;
                }
                break;
            default:
                tu1Var.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                View view3 = tu1Var.b.fragmentView;
                if (view3 != null) {
                    view3.invalidate();
                    break;
                }
                break;
        }
    }
}
