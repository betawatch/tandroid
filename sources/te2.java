// default package

import android.animation.ValueAnimator;
import android.view.View;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class te2 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ xe2 c;
    public final /* synthetic */ View d;

    public /* synthetic */ te2(xe2 xe2Var, View view, float f, byte b) {
        this.a = b;
        this.c = xe2Var;
        this.d = view;
        this.b = f;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        float f = this.b;
        View view = this.d;
        xe2 xe2Var = this.c;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float measuredHeight = xe2Var.G.getMeasuredHeight();
                qx1 qx1Var = xe2Var.F;
                ys0 ys0Var = (ys0) view;
                float measuredHeight2 = ((((measuredHeight - qx1Var.Y9) - qx1Var.kb) / 2.0f) - (ys0Var.getMeasuredHeight() / 2.0f)) + qx1Var.Y9;
                ys0Var.setTranslationY(((((float) ys0Var.getTop()) > measuredHeight2 ? measuredHeight2 - ys0Var.getTop() : 0.0f) * floatValue) + ((1.0f - floatValue) * f));
                break;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float measuredHeight3 = xe2Var.G.getMeasuredHeight();
                qx1 qx1Var2 = xe2Var.F;
                iee ieeVar = (iee) view;
                float measuredHeight4 = ((((measuredHeight3 - qx1Var2.Y9) - qx1Var2.kb) / 2.0f) - (ieeVar.getMeasuredHeight() / 2.0f)) + qx1Var2.Y9;
                ieeVar.setTranslationY(((((float) ieeVar.getTop()) > measuredHeight4 ? measuredHeight4 - ieeVar.getTop() : 0.0f) * floatValue2) + ((1.0f - floatValue2) * f));
                break;
        }
    }
}
