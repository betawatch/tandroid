// default package

import android.animation.ValueAnimator;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hm implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ float c;
    public final /* synthetic */ float d;
    public final /* synthetic */ float e;
    public final /* synthetic */ Object f;

    public /* synthetic */ hm(Object obj, float f, float f2, float f3, float f4, byte b) {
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
                om omVar = (om) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                omVar.lastDrawnCy = ol.S1(f4, f3, floatValue);
                omVar.lastDrawnCx = ol.S1(f2, f, floatValue);
                break;
            case 1:
                vl1 vl1Var = (vl1) obj;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vl1Var.k = jg4.A(f3, f4, floatValue2, f4);
                vl1Var.l = jg4.A(f, f2, floatValue2, f2);
                vl1Var.a.a(f3, f, false);
                break;
            case 2:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj;
                int i = ChatActivityEnterView.Y7;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float A = jg4.A(f3, f4, floatValue3, f4);
                pda pdaVar = chatActivityEnterView.q0;
                if (pdaVar != null) {
                    pdaVar.setAlpha(((f - f2) * floatValue3) + f2);
                    chatActivityEnterView.q0.setTranslationX(A);
                }
                chatActivityEnterView.R0.setTranslationX(A);
                chatActivityEnterView.H = A;
                chatActivityEnterView.B2();
                break;
            case 3:
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qv4 qv4Var = ((wn3) ((vn3) obj).b).a;
                qv4Var.d = jg4.A(f3, f4, floatValue4, f4);
                qv4Var.i = jg4.A(f, f2, floatValue4, f2);
                break;
            default:
                wc1 wc1Var = (wc1) obj;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zt9 zt9Var = wc1Var.a;
                zt9Var.setScaleX(ol.S1(f4, f3, floatValue5));
                zt9Var.setScaleY(ol.S1(f4, f3, floatValue5));
                zt9Var.setTranslationX(f2 * floatValue5);
                zt9Var.setTranslationY(f * floatValue5);
                float f5 = 1.0f - floatValue5;
                zt9Var.setAlpha(f5);
                wc1Var.s = f5;
                wc1Var.invalidate();
                break;
        }
    }
}
