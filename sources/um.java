// default package

import android.animation.ValueAnimator;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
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
                gm1Var.k = io4.z(f3, f4, floatValue2, f4);
                gm1Var.l = io4.z(f, f2, floatValue2, f2);
                gm1Var.a.a(f3, f, false);
                break;
            case 2:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj;
                int i = ChatActivityEnterView.U7;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float z = io4.z(f3, f4, floatValue3, f4);
                cha chaVar = chatActivityEnterView.q0;
                if (chaVar != null) {
                    chaVar.setAlpha(((f - f2) * floatValue3) + f2);
                    chatActivityEnterView.q0.setTranslationX(z);
                }
                chatActivityEnterView.R0.setTranslationX(z);
                chatActivityEnterView.H = z;
                chatActivityEnterView.z2();
                break;
            case 3:
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ww4 ww4Var = ((ro3) ((qo3) obj).b).a;
                ww4Var.d = io4.z(f3, f4, floatValue4, f4);
                ww4Var.i = io4.z(f, f2, floatValue4, f2);
                break;
            default:
                kd1 kd1Var = (kd1) obj;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                lx9 lx9Var = kd1Var.a;
                lx9Var.setScaleX(bm.U1(f4, f3, floatValue5));
                lx9Var.setScaleY(bm.U1(f4, f3, floatValue5));
                lx9Var.setTranslationX(f2 * floatValue5);
                lx9Var.setTranslationY(f * floatValue5);
                float f5 = 1.0f - floatValue5;
                lx9Var.setAlpha(f5);
                kd1Var.s = f5;
                kd1Var.invalidate();
                break;
        }
    }
}
