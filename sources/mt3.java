// default package

import android.animation.ValueAnimator;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.e;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mt3 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ut3 b;

    public /* synthetic */ mt3(ut3 ut3Var, byte b) {
        this.a = b;
        this.b = ut3Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ut3 ut3Var = this.b;
        switch (b) {
            case 0:
                e eVar = ut3Var.f;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ChatActivityEnterView chatActivityEnterView = eVar.a;
                chatActivityEnterView.D1 = floatValue;
                chatActivityEnterView.E2();
                break;
            case 1:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ut3Var.f0 = floatValue2;
                ut3Var.f.e(floatValue2);
                break;
            default:
                ut3Var.J0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                pw1 pw1Var = ut3Var.I0;
                if (pw1Var != null && !pw1Var.g0()) {
                    ut3Var.I0.e0();
                    break;
                }
                break;
        }
    }
}
