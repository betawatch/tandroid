// default package

import android.animation.ValueAnimator;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.d;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gn3 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ on3 b;

    public /* synthetic */ gn3(on3 on3Var, byte b) {
        this.a = b;
        this.b = on3Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        on3 on3Var = this.b;
        switch (b) {
            case 0:
                d dVar = on3Var.f;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ChatActivityEnterView chatActivityEnterView = dVar.a;
                chatActivityEnterView.A1 = floatValue;
                chatActivityEnterView.x2();
                break;
            case 1:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                on3Var.c0 = floatValue2;
                on3Var.f.e(floatValue2);
                break;
            default:
                on3Var.G0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ut1 ut1Var = on3Var.F0;
                if (ut1Var != null && !ut1Var.e0()) {
                    on3Var.F0.c0();
                    break;
                }
                break;
        }
    }
}
