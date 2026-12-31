// default package

import android.animation.ValueAnimator;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.l;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class nv1 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ChatActivityEnterView b;

    public /* synthetic */ nv1(ChatActivityEnterView chatActivityEnterView, byte b) {
        this.a = b;
        this.b = chatActivityEnterView;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        ma2 I0;
        byte b = this.a;
        ChatActivityEnterView chatActivityEnterView = this.b;
        switch (b) {
            case 0:
                float f = ChatActivityEnterView.s9;
                chatActivityEnterView.M7 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (chatActivityEnterView.v8 && (I0 = chatActivityEnterView.I0()) != null) {
                    I0.setInputBubbleExtraAlpha(1.0f);
                }
                chatActivityEnterView.invalidate();
                break;
            case 1:
                float f2 = ChatActivityEnterView.s9;
                chatActivityEnterView.h8 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                chatActivityEnterView.invalidate();
                break;
            case 2:
                float f3 = ChatActivityEnterView.s9;
                chatActivityEnterView.I7 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                chatActivityEnterView.invalidate();
                break;
            case 3:
                float f4 = ChatActivityEnterView.s9;
                chatActivityEnterView.J7 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ChatActivityEnterView.RecordCircle recordCircle = chatActivityEnterView.F2;
                if (recordCircle != null) {
                    recordCircle.invalidate();
                }
                chatActivityEnterView.invalidate();
                break;
            case 4:
                float f5 = ChatActivityEnterView.s9;
                chatActivityEnterView.K7 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ChatActivityEnterView.RecordCircle recordCircle2 = chatActivityEnterView.F2;
                if (recordCircle2 != null) {
                    recordCircle2.invalidate();
                    break;
                }
                break;
            case 5:
                float f6 = ChatActivityEnterView.s9;
                chatActivityEnterView.L7 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                l lVar = chatActivityEnterView.G2;
                if (lVar != null) {
                    lVar.invalidate();
                    break;
                }
                break;
            case 6:
                float f7 = ChatActivityEnterView.s9;
                chatActivityEnterView.J5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                chatActivityEnterView.r();
                break;
            case 7:
                float f8 = ChatActivityEnterView.s9;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                chatActivityEnterView.R1 = floatValue;
                ma2 I02 = chatActivityEnterView.I0();
                if (I02 != null) {
                    I02.setInputBubbleExtraAlpha(1.0f - floatValue);
                }
                rw1 rw1Var = chatActivityEnterView.i1;
                if (rw1Var != null) {
                    rw1Var.invalidate();
                    break;
                }
                break;
            case 8:
                float f9 = ChatActivityEnterView.s9;
                dx1 dx1Var = chatActivityEnterView.B2;
                if (dx1Var != null) {
                    dx1Var.setTranslationX(dx1Var.a);
                    break;
                }
                break;
            case 9:
                float f10 = ChatActivityEnterView.s9;
                chatActivityEnterView.e2.invalidate();
                break;
            case 10:
                float f11 = ChatActivityEnterView.s9;
                chatActivityEnterView.e2.invalidate();
                break;
            case 11:
                float f12 = ChatActivityEnterView.s9;
                chatActivityEnterView.A0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ny1 ny1Var = chatActivityEnterView.Y0;
                if (ny1Var != null) {
                    ny1Var.Y();
                    break;
                }
                break;
            case 12:
                float f13 = ChatActivityEnterView.s9;
                chatActivityEnterView.B2.setTranslationX(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 13:
                float f14 = ChatActivityEnterView.s9;
                dx1 dx1Var2 = chatActivityEnterView.B2;
                if (dx1Var2 != null) {
                    dx1Var2.setTranslationX(dx1Var2.a);
                    break;
                }
                break;
            case 14:
                float f15 = ChatActivityEnterView.s9;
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
                float f16 = ChatActivityEnterView.s9;
                chatActivityEnterView.F2.setTransformToSeekbar(((Float) valueAnimator.getAnimatedValue()).floatValue());
                if (!chatActivityEnterView.g1) {
                    chatActivityEnterView.l1.setAlpha(chatActivityEnterView.M1 ? 1.0f : chatActivityEnterView.F2.getTransformToSeekbarProgressStep3());
                    chatActivityEnterView.l1.invalidate();
                }
                chatActivityEnterView.e1();
                break;
            case 16:
                float f17 = ChatActivityEnterView.s9;
                chatActivityEnterView.getClass();
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                chatActivityEnterView.o2.setScaleX(pm.V1(0.6f, 1.0f, floatValue2));
                chatActivityEnterView.o2.setScaleY(pm.V1(0.6f, 1.0f, floatValue2));
                chatActivityEnterView.o2.setAlpha(floatValue2);
                break;
            case 17:
                float f18 = ChatActivityEnterView.s9;
                chatActivityEnterView.w(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            default:
                float f19 = ChatActivityEnterView.s9;
                chatActivityEnterView.X8 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                chatActivityEnterView.A2();
                break;
        }
    }
}
