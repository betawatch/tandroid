// default package

import android.animation.ValueAnimator;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.e;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class fs3 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ns3 b;

    public /* synthetic */ fs3(ns3 ns3Var, byte b) {
        this.a = b;
        this.b = ns3Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ns3 ns3Var = this.b;
        switch (b) {
            case 0:
                e eVar = ns3Var.f;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ChatActivityEnterView chatActivityEnterView = eVar.a;
                chatActivityEnterView.D1 = floatValue;
                chatActivityEnterView.y2();
                break;
            case 1:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ns3Var.f0 = floatValue2;
                ns3Var.f.e(floatValue2);
                break;
            default:
                ns3Var.J0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                rv1 rv1Var = ns3Var.I0;
                if (rv1Var != null && !rv1Var.g0()) {
                    ns3Var.I0.e0();
                    break;
                }
                break;
        }
    }
}
