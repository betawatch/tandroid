// default package

import android.animation.ValueAnimator;
import android.view.View;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ox1 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ px1 b;

    public /* synthetic */ ox1(px1 px1Var, byte b) {
        this.a = b;
        this.b = px1Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        px1 px1Var = this.b;
        switch (b) {
            case 0:
                px1Var.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                View view = px1Var.b.fragmentView;
                if (view != null) {
                    view.invalidate();
                    break;
                }
                break;
            case 1:
                px1Var.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                View view2 = px1Var.b.fragmentView;
                if (view2 != null) {
                    view2.invalidate();
                    break;
                }
                break;
            default:
                px1Var.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                View view3 = px1Var.b.fragmentView;
                if (view3 != null) {
                    view3.invalidate();
                    break;
                }
                break;
        }
    }
}
