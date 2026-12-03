// default package

import android.animation.ValueAnimator;
import android.view.View;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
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
                cw1 cw1Var = qc2Var.F;
                cr0 cr0Var = (cr0) view;
                float measuredHeight2 = ((((measuredHeight - cw1Var.R9) - cw1Var.ab) / 2.0f) - (cr0Var.getMeasuredHeight() / 2.0f)) + cw1Var.R9;
                cr0Var.setTranslationY(((((float) cr0Var.getTop()) > measuredHeight2 ? measuredHeight2 - cr0Var.getTop() : 0.0f) * floatValue) + ((1.0f - floatValue) * f));
                break;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float measuredHeight3 = qc2Var.G.getMeasuredHeight();
                cw1 cw1Var2 = qc2Var.F;
                ghc ghcVar = (ghc) view;
                float measuredHeight4 = ((((measuredHeight3 - cw1Var2.R9) - cw1Var2.ab) / 2.0f) - (ghcVar.getMeasuredHeight() / 2.0f)) + cw1Var2.R9;
                ghcVar.setTranslationY(((((float) ghcVar.getTop()) > measuredHeight4 ? measuredHeight4 - ghcVar.getTop() : 0.0f) * floatValue2) + ((1.0f - floatValue2) * f));
                break;
        }
    }
}
