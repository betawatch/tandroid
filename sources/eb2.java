// default package

import android.animation.ValueAnimator;
import android.view.View;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class eb2 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ ib2 c;
    public final /* synthetic */ View d;

    public /* synthetic */ eb2(ib2 ib2Var, View view, float f, byte b) {
        this.a = b;
        this.c = ib2Var;
        this.d = view;
        this.b = f;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        float f = this.b;
        View view = this.d;
        ib2 ib2Var = this.c;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float measuredHeight = ib2Var.G.getMeasuredHeight();
                cv1 cv1Var = ib2Var.F;
                eq0 eq0Var = (eq0) view;
                float measuredHeight2 = ((((measuredHeight - cv1Var.Q9) - cv1Var.Za) / 2.0f) - (eq0Var.getMeasuredHeight() / 2.0f)) + cv1Var.Q9;
                eq0Var.setTranslationY(((((float) eq0Var.getTop()) > measuredHeight2 ? measuredHeight2 - eq0Var.getTop() : 0.0f) * floatValue) + ((1.0f - floatValue) * f));
                break;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float measuredHeight3 = ib2Var.G.getMeasuredHeight();
                cv1 cv1Var2 = ib2Var.F;
                xdc xdcVar = (xdc) view;
                float measuredHeight4 = ((((measuredHeight3 - cv1Var2.Q9) - cv1Var2.Za) / 2.0f) - (xdcVar.getMeasuredHeight() / 2.0f)) + cv1Var2.Q9;
                xdcVar.setTranslationY(((((float) xdcVar.getTop()) > measuredHeight4 ? measuredHeight4 - xdcVar.getTop() : 0.0f) * floatValue2) + ((1.0f - floatValue2) * f));
                break;
        }
    }
}
