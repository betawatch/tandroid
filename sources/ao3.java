// default package

import android.animation.ValueAnimator;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.d;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ao3 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ io3 b;

    public /* synthetic */ ao3(io3 io3Var, byte b) {
        this.a = b;
        this.b = io3Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        io3 io3Var = this.b;
        switch (b) {
            case 0:
                d dVar = io3Var.f;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ChatActivityEnterView chatActivityEnterView = dVar.a;
                chatActivityEnterView.A1 = floatValue;
                chatActivityEnterView.B2();
                break;
            case 1:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                io3Var.c0 = floatValue2;
                io3Var.f.e(floatValue2);
                break;
            default:
                io3Var.G0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ru1 ru1Var = io3Var.F0;
                if (ru1Var != null && !ru1Var.e0()) {
                    io3Var.F0.c0();
                    break;
                }
                break;
        }
    }
}
