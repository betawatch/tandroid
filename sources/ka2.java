// default package

import android.animation.ValueAnimator;
import android.view.View;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ka2 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ oa2 c;
    public final /* synthetic */ View d;

    public /* synthetic */ ka2(oa2 oa2Var, View view, float f, byte b) {
        this.a = b;
        this.c = oa2Var;
        this.d = view;
        this.b = f;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        float f = this.b;
        View view = this.d;
        oa2 oa2Var = this.c;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float measuredHeight = oa2Var.G.getMeasuredHeight();
                ku1 ku1Var = oa2Var.F;
                pr0 pr0Var = (pr0) view;
                float measuredHeight2 = ((((measuredHeight - ku1Var.Y9) - ku1Var.kb) / 2.0f) - (pr0Var.getMeasuredHeight() / 2.0f)) + ku1Var.Y9;
                pr0Var.setTranslationY(((((float) pr0Var.getTop()) > measuredHeight2 ? measuredHeight2 - pr0Var.getTop() : 0.0f) * floatValue) + ((1.0f - floatValue) * f));
                break;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float measuredHeight3 = oa2Var.G.getMeasuredHeight();
                ku1 ku1Var2 = oa2Var.F;
                fif fifVar = (fif) view;
                float measuredHeight4 = ((((measuredHeight3 - ku1Var2.Y9) - ku1Var2.kb) / 2.0f) - (fifVar.getMeasuredHeight() / 2.0f)) + ku1Var2.Y9;
                fifVar.setTranslationY(((((float) fifVar.getTop()) > measuredHeight4 ? measuredHeight4 - fifVar.getTop() : 0.0f) * floatValue2) + ((1.0f - floatValue2) * f));
                break;
        }
    }
}
