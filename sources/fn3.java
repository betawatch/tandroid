// default package

import android.animation.ValueAnimator;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class fn3 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ on3 b;

    public /* synthetic */ fn3(on3 on3Var, byte b) {
        this.a = b;
        this.b = on3Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        on3 on3Var = this.b;
        switch (b) {
            case 0:
                e eVar = on3Var.f;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ChatActivityEnterView chatActivityEnterView = eVar.a;
                chatActivityEnterView.D1 = floatValue;
                chatActivityEnterView.F2();
                break;
            case 1:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                on3Var.f0 = floatValue2;
                on3Var.f.e(floatValue2);
                break;
            default:
                on3Var.J0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                cr1 cr1Var = on3Var.I0;
                if (cr1Var != null && !cr1Var.g0()) {
                    on3Var.I0.e0();
                    break;
                }
                break;
        }
    }
}
