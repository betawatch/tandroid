// default package

import android.animation.ValueAnimator;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.l;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qx1 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ChatActivityEnterView b;

    public /* synthetic */ qx1(ChatActivityEnterView chatActivityEnterView, byte b) {
        this.a = b;
        this.b = chatActivityEnterView;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        dd2 H0;
        byte b = this.a;
        ChatActivityEnterView chatActivityEnterView = this.b;
        switch (b) {
            case 0:
                float f = ChatActivityEnterView.j9;
                chatActivityEnterView.E7 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (chatActivityEnterView.n8 && (H0 = chatActivityEnterView.H0()) != null) {
                    H0.setInputBubbleExtraAlpha(1.0f);
                }
                chatActivityEnterView.invalidate();
                break;
            case 1:
                float f2 = ChatActivityEnterView.j9;
                chatActivityEnterView.Z7 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                chatActivityEnterView.invalidate();
                break;
            case 2:
                float f3 = ChatActivityEnterView.j9;
                chatActivityEnterView.A7 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                chatActivityEnterView.invalidate();
                break;
            case 3:
                float f4 = ChatActivityEnterView.j9;
                chatActivityEnterView.B7 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ChatActivityEnterView.RecordCircle recordCircle = chatActivityEnterView.F2;
                if (recordCircle != null) {
                    recordCircle.invalidate();
                }
                chatActivityEnterView.invalidate();
                break;
            case 4:
                float f5 = ChatActivityEnterView.j9;
                chatActivityEnterView.C7 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ChatActivityEnterView.RecordCircle recordCircle2 = chatActivityEnterView.F2;
                if (recordCircle2 != null) {
                    recordCircle2.invalidate();
                    break;
                }
                break;
            case 5:
                float f6 = ChatActivityEnterView.j9;
                chatActivityEnterView.D7 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                l lVar = chatActivityEnterView.G2;
                if (lVar != null) {
                    lVar.invalidate();
                    break;
                }
                break;
            case 6:
                float f7 = ChatActivityEnterView.j9;
                chatActivityEnterView.J5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                chatActivityEnterView.q();
                break;
            case 7:
                float f8 = ChatActivityEnterView.j9;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                chatActivityEnterView.R1 = floatValue;
                dd2 H02 = chatActivityEnterView.H0();
                if (H02 != null) {
                    H02.setInputBubbleExtraAlpha(1.0f - floatValue);
                }
                vy1 vy1Var = chatActivityEnterView.i1;
                if (vy1Var != null) {
                    vy1Var.invalidate();
                    break;
                }
                break;
            case 8:
                float f9 = ChatActivityEnterView.j9;
                hz1 hz1Var = chatActivityEnterView.B2;
                if (hz1Var != null) {
                    hz1Var.setTranslationX(hz1Var.a);
                    break;
                }
                break;
            case 9:
                float f10 = ChatActivityEnterView.j9;
                chatActivityEnterView.e2.invalidate();
                break;
            case 10:
                float f11 = ChatActivityEnterView.j9;
                chatActivityEnterView.e2.invalidate();
                break;
            case 11:
                float f12 = ChatActivityEnterView.j9;
                chatActivityEnterView.A0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                s02 s02Var = chatActivityEnterView.Y0;
                if (s02Var != null) {
                    s02Var.Y();
                    break;
                }
                break;
            case 12:
                float f13 = ChatActivityEnterView.j9;
                chatActivityEnterView.B2.setTranslationX(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 13:
                float f14 = ChatActivityEnterView.j9;
                hz1 hz1Var2 = chatActivityEnterView.B2;
                if (hz1Var2 != null) {
                    hz1Var2.setTranslationX(hz1Var2.a);
                    break;
                }
                break;
            case 14:
                float f15 = ChatActivityEnterView.j9;
                chatActivityEnterView.U6 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                l lVar2 = chatActivityEnterView.G2;
                if (lVar2 != null) {
                    lVar2.invalidate();
                }
                ChatActivityEnterView.RecordCircle recordCircle3 = chatActivityEnterView.F2;
                if (recordCircle3 != null) {
                    recordCircle3.invalidate();
                    break;
                }
                break;
            case 15:
                float f16 = ChatActivityEnterView.j9;
                chatActivityEnterView.F2.setTransformToSeekbar(((Float) valueAnimator.getAnimatedValue()).floatValue());
                if (!chatActivityEnterView.g1) {
                    chatActivityEnterView.l1.setAlpha(chatActivityEnterView.M1 ? 1.0f : chatActivityEnterView.F2.getTransformToSeekbarProgressStep3());
                    chatActivityEnterView.l1.invalidate();
                }
                chatActivityEnterView.a1();
                break;
            case 16:
                float f17 = ChatActivityEnterView.j9;
                chatActivityEnterView.getClass();
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                chatActivityEnterView.o2.setScaleX(cm.U1(0.6f, 1.0f, floatValue2));
                chatActivityEnterView.o2.setScaleY(cm.U1(0.6f, 1.0f, floatValue2));
                chatActivityEnterView.o2.setAlpha(floatValue2);
                break;
            case 17:
                float f18 = ChatActivityEnterView.j9;
                chatActivityEnterView.v(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            default:
                float f19 = ChatActivityEnterView.j9;
                chatActivityEnterView.O8 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                chatActivityEnterView.t2();
                break;
        }
    }
}
