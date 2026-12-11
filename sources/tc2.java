// default package

import android.animation.ValueAnimator;
import android.view.View;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class tc2 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ xc2 c;
    public final /* synthetic */ View d;

    public /* synthetic */ tc2(xc2 xc2Var, View view, float f, byte b) {
        this.a = b;
        this.c = xc2Var;
        this.d = view;
        this.b = f;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        float f = this.b;
        View view = this.d;
        xc2 xc2Var = this.c;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float measuredHeight = xc2Var.G.getMeasuredHeight();
                hw1 hw1Var = xc2Var.F;
                nr0 nr0Var = (nr0) view;
                float measuredHeight2 = ((((measuredHeight - hw1Var.R9) - hw1Var.eb) / 2.0f) - (nr0Var.getMeasuredHeight() / 2.0f)) + hw1Var.R9;
                nr0Var.setTranslationY(((((float) nr0Var.getTop()) > measuredHeight2 ? measuredHeight2 - nr0Var.getTop() : 0.0f) * floatValue) + ((1.0f - floatValue) * f));
                break;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float measuredHeight3 = xc2Var.G.getMeasuredHeight();
                hw1 hw1Var2 = xc2Var.F;
                mjc mjcVar = (mjc) view;
                float measuredHeight4 = ((((measuredHeight3 - hw1Var2.R9) - hw1Var2.eb) / 2.0f) - (mjcVar.getMeasuredHeight() / 2.0f)) + hw1Var2.R9;
                mjcVar.setTranslationY(((((float) mjcVar.getTop()) > measuredHeight4 ? measuredHeight4 - mjcVar.getTop() : 0.0f) * floatValue2) + ((1.0f - floatValue2) * f));
                break;
        }
    }
}
