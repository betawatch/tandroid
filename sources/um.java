// default package

import android.animation.ValueAnimator;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class um implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ float c;
    public final /* synthetic */ float d;
    public final /* synthetic */ float e;
    public final /* synthetic */ Object f;

    public /* synthetic */ um(Object obj, float f, float f2, float f3, float f4, byte b) {
        this.a = b;
        this.f = obj;
        this.b = f;
        this.c = f2;
        this.d = f3;
        this.e = f4;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        float f = this.e;
        float f2 = this.d;
        float f3 = this.c;
        float f4 = this.b;
        Object obj = this.f;
        switch (b) {
            case 0:
                bn bnVar = (bn) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                bnVar.lastDrawnCy = bm.U1(f4, f3, floatValue);
                bnVar.lastDrawnCx = bm.U1(f2, f, floatValue);
                break;
            case 1:
                gm1 gm1Var = (gm1) obj;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gm1Var.k = jo4.z(f3, f4, floatValue2, f4);
                gm1Var.l = jo4.z(f, f2, floatValue2, f2);
                gm1Var.a.a(f3, f, false);
                break;
            case 2:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj;
                int i = ChatActivityEnterView.U7;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float z = jo4.z(f3, f4, floatValue3, f4);
                fha fhaVar = chatActivityEnterView.q0;
                if (fhaVar != null) {
                    fhaVar.setAlpha(((f - f2) * floatValue3) + f2);
                    chatActivityEnterView.q0.setTranslationX(z);
                }
                chatActivityEnterView.R0.setTranslationX(z);
                chatActivityEnterView.H = z;
                chatActivityEnterView.z2();
                break;
            case 3:
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zw4 zw4Var = ((ro3) ((qo3) obj).b).a;
                zw4Var.d = jo4.z(f3, f4, floatValue4, f4);
                zw4Var.i = jo4.z(f, f2, floatValue4, f2);
                break;
            default:
                kd1 kd1Var = (kd1) obj;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ox9 ox9Var = kd1Var.a;
                ox9Var.setScaleX(bm.U1(f4, f3, floatValue5));
                ox9Var.setScaleY(bm.U1(f4, f3, floatValue5));
                ox9Var.setTranslationX(f2 * floatValue5);
                ox9Var.setTranslationY(f * floatValue5);
                float f5 = 1.0f - floatValue5;
                ox9Var.setAlpha(f5);
                kd1Var.s = f5;
                kd1Var.invalidate();
                break;
        }
    }
}
