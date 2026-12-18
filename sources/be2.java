// default package

import android.animation.ValueAnimator;
import android.view.View;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class be2 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ fe2 c;
    public final /* synthetic */ View d;

    public /* synthetic */ be2(fe2 fe2Var, View view, float f, byte b) {
        this.a = b;
        this.c = fe2Var;
        this.d = view;
        this.b = f;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        float f = this.b;
        View view = this.d;
        fe2 fe2Var = this.c;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float measuredHeight = fe2Var.G.getMeasuredHeight();
                zw1 zw1Var = fe2Var.F;
                ds0 ds0Var = (ds0) view;
                float measuredHeight2 = ((((measuredHeight - zw1Var.V9) - zw1Var.hb) / 2.0f) - (ds0Var.getMeasuredHeight() / 2.0f)) + zw1Var.V9;
                ds0Var.setTranslationY(((((float) ds0Var.getTop()) > measuredHeight2 ? measuredHeight2 - ds0Var.getTop() : 0.0f) * floatValue) + ((1.0f - floatValue) * f));
                break;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float measuredHeight3 = fe2Var.G.getMeasuredHeight();
                zw1 zw1Var2 = fe2Var.F;
                huc hucVar = (huc) view;
                float measuredHeight4 = ((((measuredHeight3 - zw1Var2.V9) - zw1Var2.hb) / 2.0f) - (hucVar.getMeasuredHeight() / 2.0f)) + zw1Var2.V9;
                hucVar.setTranslationY(((((float) hucVar.getTop()) > measuredHeight4 ? measuredHeight4 - hucVar.getTop() : 0.0f) * floatValue2) + ((1.0f - floatValue2) * f));
                break;
        }
    }
}
