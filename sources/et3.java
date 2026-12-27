// default package

import android.animation.ValueAnimator;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class et3 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mt3 b;

    public /* synthetic */ et3(mt3 mt3Var, byte b) {
        this.a = b;
        this.b = mt3Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        mt3 mt3Var = this.b;
        switch (b) {
            case 0:
                e eVar = mt3Var.f;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ChatActivityEnterView chatActivityEnterView = eVar.a;
                chatActivityEnterView.D1 = floatValue;
                chatActivityEnterView.E2();
                break;
            case 1:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mt3Var.f0 = floatValue2;
                mt3Var.f.e(floatValue2);
                break;
            default:
                mt3Var.J0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hw1 hw1Var = mt3Var.I0;
                if (hw1Var != null && !hw1Var.g0()) {
                    mt3Var.I0.e0();
                    break;
                }
                break;
        }
    }
}
