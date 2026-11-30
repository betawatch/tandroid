// default package

import android.animation.ValueAnimator;
import android.view.View;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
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
