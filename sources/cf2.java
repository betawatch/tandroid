// default package

import android.animation.ValueAnimator;
import android.view.View;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class cf2 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ gf2 c;
    public final /* synthetic */ View d;

    public /* synthetic */ cf2(gf2 gf2Var, View view, float f, byte b) {
        this.a = b;
        this.c = gf2Var;
        this.d = view;
        this.b = f;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        float f = this.b;
        View view = this.d;
        gf2 gf2Var = this.c;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float measuredHeight = gf2Var.G.getMeasuredHeight();
                yx1 yx1Var = gf2Var.F;
                dt0 dt0Var = (dt0) view;
                float measuredHeight2 = ((((measuredHeight - yx1Var.X9) - yx1Var.jb) / 2.0f) - (dt0Var.getMeasuredHeight() / 2.0f)) + yx1Var.X9;
                dt0Var.setTranslationY(((((float) dt0Var.getTop()) > measuredHeight2 ? measuredHeight2 - dt0Var.getTop() : 0.0f) * floatValue) + ((1.0f - floatValue) * f));
                break;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float measuredHeight3 = gf2Var.G.getMeasuredHeight();
                yx1 yx1Var2 = gf2Var.F;
                pwc pwcVar = (pwc) view;
                float measuredHeight4 = ((((measuredHeight3 - yx1Var2.X9) - yx1Var2.jb) / 2.0f) - (pwcVar.getMeasuredHeight() / 2.0f)) + yx1Var2.X9;
                pwcVar.setTranslationY(((((float) pwcVar.getTop()) > measuredHeight4 ? measuredHeight4 - pwcVar.getTop() : 0.0f) * floatValue2) + ((1.0f - floatValue2) * f));
                break;
        }
    }
}
