// default package

import android.animation.ValueAnimator;
import android.view.View;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
                br0 br0Var = (br0) view;
                float measuredHeight2 = ((((measuredHeight - bw1Var.R9) - bw1Var.ab) / 2.0f) - (br0Var.getMeasuredHeight() / 2.0f)) + bw1Var.R9;
                br0Var.setTranslationY(((((float) br0Var.getTop()) > measuredHeight2 ? measuredHeight2 - br0Var.getTop() : 0.0f) * floatValue) + ((1.0f - floatValue) * f));
                break;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float measuredHeight3 = pc2Var.G.getMeasuredHeight();
                bw1 bw1Var2 = pc2Var.F;
                ghc ghcVar = (ghc) view;
                float measuredHeight4 = ((((measuredHeight3 - bw1Var2.R9) - bw1Var2.ab) / 2.0f) - (ghcVar.getMeasuredHeight() / 2.0f)) + bw1Var2.R9;
                ghcVar.setTranslationY(((((float) ghcVar.getTop()) > measuredHeight4 ? measuredHeight4 - ghcVar.getTop() : 0.0f) * floatValue2) + ((1.0f - floatValue2) * f));
                break;
        }
    }
}
