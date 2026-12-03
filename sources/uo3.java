// default package

import android.animation.ValueAnimator;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.d;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class uo3 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dp3 b;

    public /* synthetic */ uo3(dp3 dp3Var, byte b) {
        this.a = b;
        this.b = dp3Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        dp3 dp3Var = this.b;
        switch (b) {
            case 0:
                d dVar = dp3Var.f;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ChatActivityEnterView chatActivityEnterView = dVar.a;
                chatActivityEnterView.A1 = floatValue;
                chatActivityEnterView.w2();
                break;
            case 1:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                dp3Var.c0 = floatValue2;
                dp3Var.f.e(floatValue2);
                break;
            default:
                dp3Var.G0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                uu1 uu1Var = dp3Var.F0;
                if (uu1Var != null && !uu1Var.e0()) {
                    dp3Var.F0.c0();
                    break;
                }
                break;
        }
    }
}
