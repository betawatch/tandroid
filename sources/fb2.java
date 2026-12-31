// default package

import android.animation.ValueAnimator;
import android.view.View;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class fb2 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ jb2 c;
    public final /* synthetic */ View d;

    public /* synthetic */ fb2(jb2 jb2Var, View view, float f, byte b) {
        this.a = b;
        this.c = jb2Var;
        this.d = view;
        this.b = f;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        float f = this.b;
        View view = this.d;
        jb2 jb2Var = this.c;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float measuredHeight = jb2Var.G.getMeasuredHeight();
                wu1 wu1Var = jb2Var.F;
                sr0 sr0Var = (sr0) view;
                float measuredHeight2 = ((((measuredHeight - wu1Var.Y9) - wu1Var.kb) / 2.0f) - (sr0Var.getMeasuredHeight() / 2.0f)) + wu1Var.Y9;
                sr0Var.setTranslationY(((((float) sr0Var.getTop()) > measuredHeight2 ? measuredHeight2 - sr0Var.getTop() : 0.0f) * floatValue) + ((1.0f - floatValue) * f));
                break;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float measuredHeight3 = jb2Var.G.getMeasuredHeight();
                wu1 wu1Var2 = jb2Var.F;
                gif gifVar = (gif) view;
                float measuredHeight4 = ((((measuredHeight3 - wu1Var2.Y9) - wu1Var2.kb) / 2.0f) - (gifVar.getMeasuredHeight() / 2.0f)) + wu1Var2.Y9;
                gifVar.setTranslationY(((((float) gifVar.getTop()) > measuredHeight4 ? measuredHeight4 - gifVar.getTop() : 0.0f) * floatValue2) + ((1.0f - floatValue2) * f));
                break;
        }
    }
}
