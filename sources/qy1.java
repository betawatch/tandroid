// default package

import android.animation.ValueAnimator;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.l;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qy1 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ChatActivityEnterView b;

    public /* synthetic */ qy1(ChatActivityEnterView chatActivityEnterView, byte b) {
        this.a = b;
        this.b = chatActivityEnterView;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        ee2 I0;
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
                ee2 I02 = chatActivityEnterView.I0();
                if (I02 != null) {
                    I02.setInputBubbleExtraAlpha(1.0f - floatValue);
                }
                tz1 tz1Var = chatActivityEnterView.i1;
                if (tz1Var != null) {
                    tz1Var.invalidate();
                    break;
                }
                break;
            case 8:
                float f9 = ChatActivityEnterView.s9;
                f02 f02Var = chatActivityEnterView.B2;
                if (f02Var != null) {
                    f02Var.setTranslationX(f02Var.a);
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
                q12 q12Var = chatActivityEnterView.Y0;
                if (q12Var != null) {
                    q12Var.Y();
                    break;
                }
                break;
            case 12:
                float f13 = ChatActivityEnterView.s9;
                chatActivityEnterView.B2.setTranslationX(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 13:
                float f14 = ChatActivityEnterView.s9;
                f02 f02Var2 = chatActivityEnterView.B2;
                if (f02Var2 != null) {
                    f02Var2.setTranslationX(f02Var2.a);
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
                chatActivityEnterView.d1();
                break;
            case 16:
                float f17 = ChatActivityEnterView.s9;
                chatActivityEnterView.getClass();
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                chatActivityEnterView.o2.setScaleX(cn.V1(0.6f, 1.0f, floatValue2));
                chatActivityEnterView.o2.setScaleY(cn.V1(0.6f, 1.0f, floatValue2));
                chatActivityEnterView.o2.setAlpha(floatValue2);
                break;
            case 17:
                float f18 = ChatActivityEnterView.s9;
                chatActivityEnterView.x(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            default:
                float f19 = ChatActivityEnterView.s9;
                chatActivityEnterView.X8 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                chatActivityEnterView.z2();
                break;
        }
    }
}
