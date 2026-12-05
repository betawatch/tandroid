// default package

import android.animation.ValueAnimator;
import android.view.View;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class lc2 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ pc2 c;
    public final /* synthetic */ View d;

    public /* synthetic */ lc2(pc2 pc2Var, View view, float f, byte b) {
        this.a = b;
        this.c = pc2Var;
        this.d = view;
        this.b = f;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        float f = this.b;
        View view = this.d;
        pc2 pc2Var = this.c;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float measuredHeight = pc2Var.G.getMeasuredHeight();
                bw1 bw1Var = pc2Var.F;
                cr0 cr0Var = (cr0) view;
                float measuredHeight2 = ((((measuredHeight - bw1Var.R9) - bw1Var.ab) / 2.0f) - (cr0Var.getMeasuredHeight() / 2.0f)) + bw1Var.R9;
                cr0Var.setTranslationY(((((float) cr0Var.getTop()) > measuredHeight2 ? measuredHeight2 - cr0Var.getTop() : 0.0f) * floatValue) + ((1.0f - floatValue) * f));
                break;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float measuredHeight3 = pc2Var.G.getMeasuredHeight();
                bw1 bw1Var2 = pc2Var.F;
                vic vicVar = (vic) view;
                float measuredHeight4 = ((((measuredHeight3 - bw1Var2.R9) - bw1Var2.ab) / 2.0f) - (vicVar.getMeasuredHeight() / 2.0f)) + bw1Var2.R9;
                vicVar.setTranslationY(((((float) vicVar.getTop()) > measuredHeight4 ? measuredHeight4 - vicVar.getTop() : 0.0f) * floatValue2) + ((1.0f - floatValue2) * f));
                break;
        }
    }
}
