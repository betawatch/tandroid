// default package

import android.animation.ValueAnimator;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.d;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class up3 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cq3 b;

    public /* synthetic */ up3(cq3 cq3Var, byte b) {
        this.a = b;
        this.b = cq3Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        cq3 cq3Var = this.b;
        switch (b) {
            case 0:
                d dVar = cq3Var.f;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ChatActivityEnterView chatActivityEnterView = dVar.a;
                chatActivityEnterView.A1 = floatValue;
                chatActivityEnterView.w2();
                break;
            case 1:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                cq3Var.c0 = floatValue2;
                cq3Var.f.e(floatValue2);
                break;
            default:
                cq3Var.G0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ru1 ru1Var = cq3Var.F0;
                if (ru1Var != null && !ru1Var.g0()) {
                    cq3Var.F0.e0();
                    break;
                }
                break;
        }
    }
}
