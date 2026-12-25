// default package

import android.animation.ValueAnimator;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.e;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class kt3 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ st3 b;

    public /* synthetic */ kt3(st3 st3Var, byte b) {
        this.a = b;
        this.b = st3Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        st3 st3Var = this.b;
        switch (b) {
            case 0:
                e eVar = st3Var.f;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ChatActivityEnterView chatActivityEnterView = eVar.a;
                chatActivityEnterView.D1 = floatValue;
                chatActivityEnterView.E2();
                break;
            case 1:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                st3Var.f0 = floatValue2;
                st3Var.f.e(floatValue2);
                break;
            default:
                st3Var.J0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nw1 nw1Var = st3Var.I0;
                if (nw1Var != null && !nw1Var.g0()) {
                    st3Var.I0.e0();
                    break;
                }
                break;
        }
    }
}
