// default package

import android.animation.ValueAnimator;
import android.view.View;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class bf2 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ ff2 c;
    public final /* synthetic */ View d;

    public /* synthetic */ bf2(ff2 ff2Var, View view, float f, byte b) {
        this.a = b;
        this.c = ff2Var;
        this.d = view;
        this.b = f;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        float f = this.b;
        View view = this.d;
        ff2 ff2Var = this.c;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float measuredHeight = ff2Var.G.getMeasuredHeight();
                wx1 wx1Var = ff2Var.F;
                ct0 ct0Var = (ct0) view;
                float measuredHeight2 = ((((measuredHeight - wx1Var.X9) - wx1Var.jb) / 2.0f) - (ct0Var.getMeasuredHeight() / 2.0f)) + wx1Var.X9;
                ct0Var.setTranslationY(((((float) ct0Var.getTop()) > measuredHeight2 ? measuredHeight2 - ct0Var.getTop() : 0.0f) * floatValue) + ((1.0f - floatValue) * f));
                break;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float measuredHeight3 = ff2Var.G.getMeasuredHeight();
                wx1 wx1Var2 = ff2Var.F;
                gvc gvcVar = (gvc) view;
                float measuredHeight4 = ((((measuredHeight3 - wx1Var2.X9) - wx1Var2.jb) / 2.0f) - (gvcVar.getMeasuredHeight() / 2.0f)) + wx1Var2.X9;
                gvcVar.setTranslationY(((((float) gvcVar.getTop()) > measuredHeight4 ? measuredHeight4 - gvcVar.getTop() : 0.0f) * floatValue2) + ((1.0f - floatValue2) * f));
                break;
        }
    }
}
