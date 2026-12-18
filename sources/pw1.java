// default package

import android.animation.ValueAnimator;
import android.view.View;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pw1 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qw1 b;

    public /* synthetic */ pw1(qw1 qw1Var, byte b) {
        this.a = b;
        this.b = qw1Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        qw1 qw1Var = this.b;
        switch (b) {
            case 0:
                qw1Var.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                View view = qw1Var.b.fragmentView;
                if (view != null) {
                    view.invalidate();
                    break;
                }
                break;
            case 1:
                qw1Var.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                View view2 = qw1Var.b.fragmentView;
                if (view2 != null) {
                    view2.invalidate();
                    break;
                }
                break;
            default:
                qw1Var.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                View view3 = qw1Var.b.fragmentView;
                if (view3 != null) {
                    view3.invalidate();
                    break;
                }
                break;
        }
    }
}
