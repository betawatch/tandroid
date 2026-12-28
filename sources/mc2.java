// default package

import android.animation.ValueAnimator;
import android.view.View;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class mc2 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ qc2 c;
    public final /* synthetic */ View d;

    public /* synthetic */ mc2(qc2 qc2Var, View view, float f, byte b) {
        this.a = b;
        this.c = qc2Var;
        this.d = view;
        this.b = f;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        float f = this.b;
        View view = this.d;
        qc2 qc2Var = this.c;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float measuredHeight = qc2Var.G.getMeasuredHeight();
                yv1 yv1Var = qc2Var.F;
                as0 as0Var = (as0) view;
                float measuredHeight2 = ((((measuredHeight - yv1Var.Y9) - yv1Var.kb) / 2.0f) - (as0Var.getMeasuredHeight() / 2.0f)) + yv1Var.Y9;
                as0Var.setTranslationY(((((float) as0Var.getTop()) > measuredHeight2 ? measuredHeight2 - as0Var.getTop() : 0.0f) * floatValue) + ((1.0f - floatValue) * f));
                break;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float measuredHeight3 = qc2Var.G.getMeasuredHeight();
                yv1 yv1Var2 = qc2Var.F;
                j6f j6fVar = (j6f) view;
                float measuredHeight4 = ((((measuredHeight3 - yv1Var2.Y9) - yv1Var2.kb) / 2.0f) - (j6fVar.getMeasuredHeight() / 2.0f)) + yv1Var2.Y9;
                j6fVar.setTranslationY(((((float) j6fVar.getTop()) > measuredHeight4 ? measuredHeight4 - j6fVar.getTop() : 0.0f) * floatValue2) + ((1.0f - floatValue2) * f));
                break;
        }
    }
}
