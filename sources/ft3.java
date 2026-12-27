// default package

import android.animation.ValueAnimator;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.e;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ft3 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nt3 b;

    public /* synthetic */ ft3(nt3 nt3Var, byte b) {
        this.a = b;
        this.b = nt3Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        nt3 nt3Var = this.b;
        switch (b) {
            case 0:
                e eVar = nt3Var.f;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ChatActivityEnterView chatActivityEnterView = eVar.a;
                chatActivityEnterView.D1 = floatValue;
                chatActivityEnterView.E2();
                break;
            case 1:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nt3Var.f0 = floatValue2;
                nt3Var.f.e(floatValue2);
                break;
            default:
                nt3Var.J0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                iw1 iw1Var = nt3Var.I0;
                if (iw1Var != null && !iw1Var.g0()) {
                    nt3Var.I0.e0();
                    break;
                }
                break;
        }
    }
}
