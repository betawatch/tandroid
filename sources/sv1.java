// default package

import android.animation.ValueAnimator;
import android.view.View;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sv1 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tv1 b;

    public /* synthetic */ sv1(tv1 tv1Var, byte b) {
        this.a = b;
        this.b = tv1Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        tv1 tv1Var = this.b;
        switch (b) {
            case 0:
                tv1Var.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                View view = tv1Var.b.fragmentView;
                if (view != null) {
                    view.invalidate();
                    break;
                }
                break;
            case 1:
                tv1Var.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                View view2 = tv1Var.b.fragmentView;
                if (view2 != null) {
                    view2.invalidate();
                    break;
                }
                break;
            default:
                tv1Var.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                View view3 = tv1Var.b.fragmentView;
                if (view3 != null) {
                    view3.invalidate();
                    break;
                }
                break;
        }
    }
}
