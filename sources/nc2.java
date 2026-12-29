// default package

import android.animation.ValueAnimator;
import android.view.View;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class nc2 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ rc2 c;
    public final /* synthetic */ View d;

    public /* synthetic */ nc2(rc2 rc2Var, View view, float f, byte b) {
        this.a = b;
        this.c = rc2Var;
        this.d = view;
        this.b = f;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        float f = this.b;
        View view = this.d;
        rc2 rc2Var = this.c;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float measuredHeight = rc2Var.G.getMeasuredHeight();
                yv1 yv1Var = rc2Var.F;
                as0 as0Var = (as0) view;
                float measuredHeight2 = ((((measuredHeight - yv1Var.Y9) - yv1Var.kb) / 2.0f) - (as0Var.getMeasuredHeight() / 2.0f)) + yv1Var.Y9;
                as0Var.setTranslationY(((((float) as0Var.getTop()) > measuredHeight2 ? measuredHeight2 - as0Var.getTop() : 0.0f) * floatValue) + ((1.0f - floatValue) * f));
                break;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float measuredHeight3 = rc2Var.G.getMeasuredHeight();
                yv1 yv1Var2 = rc2Var.F;
                baf bafVar = (baf) view;
                float measuredHeight4 = ((((measuredHeight3 - yv1Var2.Y9) - yv1Var2.kb) / 2.0f) - (bafVar.getMeasuredHeight() / 2.0f)) + yv1Var2.Y9;
                bafVar.setTranslationY(((((float) bafVar.getTop()) > measuredHeight4 ? measuredHeight4 - bafVar.getTop() : 0.0f) * floatValue2) + ((1.0f - floatValue2) * f));
                break;
        }
    }
}
