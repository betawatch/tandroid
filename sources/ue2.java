// default package

import android.animation.ValueAnimator;
import android.view.View;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class ue2 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ ye2 c;
    public final /* synthetic */ View d;

    public /* synthetic */ ue2(ye2 ye2Var, View view, float f, byte b) {
        this.a = b;
        this.c = ye2Var;
        this.d = view;
        this.b = f;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        float f = this.b;
        View view = this.d;
        ye2 ye2Var = this.c;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float measuredHeight = ye2Var.G.getMeasuredHeight();
                rx1 rx1Var = ye2Var.F;
                ys0 ys0Var = (ys0) view;
                float measuredHeight2 = ((((measuredHeight - rx1Var.Y9) - rx1Var.kb) / 2.0f) - (ys0Var.getMeasuredHeight() / 2.0f)) + rx1Var.Y9;
                ys0Var.setTranslationY(((((float) ys0Var.getTop()) > measuredHeight2 ? measuredHeight2 - ys0Var.getTop() : 0.0f) * floatValue) + ((1.0f - floatValue) * f));
                break;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float measuredHeight3 = ye2Var.G.getMeasuredHeight();
                rx1 rx1Var2 = ye2Var.F;
                ufe ufeVar = (ufe) view;
                float measuredHeight4 = ((((measuredHeight3 - rx1Var2.Y9) - rx1Var2.kb) / 2.0f) - (ufeVar.getMeasuredHeight() / 2.0f)) + rx1Var2.Y9;
                ufeVar.setTranslationY(((((float) ufeVar.getTop()) > measuredHeight4 ? measuredHeight4 - ufeVar.getTop() : 0.0f) * floatValue2) + ((1.0f - floatValue2) * f));
                break;
        }
    }
}
