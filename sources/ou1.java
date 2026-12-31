// default package

import android.animation.ValueAnimator;
import android.view.View;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class ou1 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pu1 b;

    public /* synthetic */ ou1(pu1 pu1Var, byte b) {
        this.a = b;
        this.b = pu1Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        pu1 pu1Var = this.b;
        switch (b) {
            case 0:
                pu1Var.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                View view = pu1Var.b.fragmentView;
                if (view != null) {
                    view.invalidate();
                    break;
                }
                break;
            case 1:
                pu1Var.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                View view2 = pu1Var.b.fragmentView;
                if (view2 != null) {
                    view2.invalidate();
                    break;
                }
                break;
            default:
                pu1Var.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                View view3 = pu1Var.b.fragmentView;
                if (view3 != null) {
                    view3.invalidate();
                    break;
                }
                break;
        }
    }
}
