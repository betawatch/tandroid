// default package

import android.animation.ValueAnimator;
import android.view.View;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class qc2 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ uc2 c;
    public final /* synthetic */ View d;

    public /* synthetic */ qc2(uc2 uc2Var, View view, float f, byte b) {
        this.a = b;
        this.c = uc2Var;
        this.d = view;
        this.b = f;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        float f = this.b;
        View view = this.d;
        uc2 uc2Var = this.c;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float measuredHeight = uc2Var.G.getMeasuredHeight();
                gw1 gw1Var = uc2Var.F;
                hr0 hr0Var = (hr0) view;
                float measuredHeight2 = ((((measuredHeight - gw1Var.R9) - gw1Var.ab) / 2.0f) - (hr0Var.getMeasuredHeight() / 2.0f)) + gw1Var.R9;
                hr0Var.setTranslationY(((((float) hr0Var.getTop()) > measuredHeight2 ? measuredHeight2 - hr0Var.getTop() : 0.0f) * floatValue) + ((1.0f - floatValue) * f));
                break;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float measuredHeight3 = uc2Var.G.getMeasuredHeight();
                gw1 gw1Var2 = uc2Var.F;
                cjc cjcVar = (cjc) view;
                float measuredHeight4 = ((((measuredHeight3 - gw1Var2.R9) - gw1Var2.ab) / 2.0f) - (cjcVar.getMeasuredHeight() / 2.0f)) + gw1Var2.R9;
                cjcVar.setTranslationY(((((float) cjcVar.getTop()) > measuredHeight4 ? measuredHeight4 - cjcVar.getTop() : 0.0f) * floatValue2) + ((1.0f - floatValue2) * f));
                break;
        }
    }
}
