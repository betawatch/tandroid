// default package

import android.animation.ValueAnimator;
import android.view.View;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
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
                cv1 cv1Var = jb2Var.F;
                eq0 eq0Var = (eq0) view;
                float measuredHeight2 = ((((measuredHeight - cv1Var.R9) - cv1Var.ab) / 2.0f) - (eq0Var.getMeasuredHeight() / 2.0f)) + cv1Var.R9;
                eq0Var.setTranslationY(((((float) eq0Var.getTop()) > measuredHeight2 ? measuredHeight2 - eq0Var.getTop() : 0.0f) * floatValue) + ((1.0f - floatValue) * f));
                break;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float measuredHeight3 = jb2Var.G.getMeasuredHeight();
                cv1 cv1Var2 = jb2Var.F;
                efc efcVar = (efc) view;
                float measuredHeight4 = ((((measuredHeight3 - cv1Var2.R9) - cv1Var2.ab) / 2.0f) - (efcVar.getMeasuredHeight() / 2.0f)) + cv1Var2.R9;
                efcVar.setTranslationY(((((float) efcVar.getTop()) > measuredHeight4 ? measuredHeight4 - efcVar.getTop() : 0.0f) * floatValue2) + ((1.0f - floatValue2) * f));
                break;
        }
    }
}
