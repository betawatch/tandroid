// default package

import android.animation.ValueAnimator;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.e;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class fq3 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nq3 b;

    public /* synthetic */ fq3(nq3 nq3Var, byte b) {
        this.a = b;
        this.b = nq3Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        nq3 nq3Var = this.b;
        switch (b) {
            case 0:
                e eVar = nq3Var.f;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ChatActivityEnterView chatActivityEnterView = eVar.a;
                chatActivityEnterView.D1 = floatValue;
                chatActivityEnterView.E2();
                break;
            case 1:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nq3Var.f0 = floatValue2;
                nq3Var.f.e(floatValue2);
                break;
            default:
                nq3Var.J0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                uu1 uu1Var = nq3Var.I0;
                if (uu1Var != null && !uu1Var.g0()) {
                    nq3Var.I0.e0();
                    break;
                }
                break;
        }
    }
}
