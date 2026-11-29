// default package

import android.animation.ValueAnimator;
import android.view.View;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class bc2 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ fc2 c;
    public final /* synthetic */ View d;

    public /* synthetic */ bc2(fc2 fc2Var, View view, float f, byte b) {
        this.a = b;
        this.c = fc2Var;
        this.d = view;
        this.b = f;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        float f = this.b;
        View view = this.d;
        fc2 fc2Var = this.c;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float measuredHeight = fc2Var.G.getMeasuredHeight();
                zv1 zv1Var = fc2Var.F;
                er0 er0Var = (er0) view;
                float measuredHeight2 = ((((measuredHeight - zv1Var.Q9) - zv1Var.Za) / 2.0f) - (er0Var.getMeasuredHeight() / 2.0f)) + zv1Var.Q9;
                er0Var.setTranslationY(((((float) er0Var.getTop()) > measuredHeight2 ? measuredHeight2 - er0Var.getTop() : 0.0f) * floatValue) + ((1.0f - floatValue) * f));
                break;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float measuredHeight3 = fc2Var.G.getMeasuredHeight();
                zv1 zv1Var2 = fc2Var.F;
                iec iecVar = (iec) view;
                float measuredHeight4 = ((((measuredHeight3 - zv1Var2.Q9) - zv1Var2.Za) / 2.0f) - (iecVar.getMeasuredHeight() / 2.0f)) + zv1Var2.Q9;
                iecVar.setTranslationY(((((float) iecVar.getTop()) > measuredHeight4 ? measuredHeight4 - iecVar.getTop() : 0.0f) * floatValue2) + ((1.0f - floatValue2) * f));
                break;
        }
    }
}
