// default package

import android.animation.ValueAnimator;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.d;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rp3 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zp3 b;

    public /* synthetic */ rp3(zp3 zp3Var, byte b) {
        this.a = b;
        this.b = zp3Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        zp3 zp3Var = this.b;
        switch (b) {
            case 0:
                d dVar = zp3Var.f;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ChatActivityEnterView chatActivityEnterView = dVar.a;
                chatActivityEnterView.A1 = floatValue;
                chatActivityEnterView.v2();
                break;
            case 1:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zp3Var.c0 = floatValue2;
                zp3Var.f.e(floatValue2);
                break;
            default:
                zp3Var.G0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yu1 yu1Var = zp3Var.F0;
                if (yu1Var != null && !yu1Var.f0()) {
                    zp3Var.F0.d0();
                    break;
                }
                break;
        }
    }
}
