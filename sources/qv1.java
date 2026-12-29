// default package

import android.animation.ValueAnimator;
import android.view.View;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class qv1 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rv1 b;

    public /* synthetic */ qv1(rv1 rv1Var, byte b) {
        this.a = b;
        this.b = rv1Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        rv1 rv1Var = this.b;
        switch (b) {
            case 0:
                rv1Var.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                View view = rv1Var.b.fragmentView;
                if (view != null) {
                    view.invalidate();
                    break;
                }
                break;
            case 1:
                rv1Var.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                View view2 = rv1Var.b.fragmentView;
                if (view2 != null) {
                    view2.invalidate();
                    break;
                }
                break;
            default:
                rv1Var.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                View view3 = rv1Var.b.fragmentView;
                if (view3 != null) {
                    view3.invalidate();
                    break;
                }
                break;
        }
    }
}
