// default package

import android.animation.ValueAnimator;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.l;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tw1 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ChatActivityEnterView b;

    public /* synthetic */ tw1(ChatActivityEnterView chatActivityEnterView, byte b) {
        this.a = b;
        this.b = chatActivityEnterView;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ChatActivityEnterView chatActivityEnterView = this.b;
        switch (b) {
            case 0:
                int i = ChatActivityEnterView.f8;
                chatActivityEnterView.G5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                chatActivityEnterView.p();
                break;
            case 1:
                int i2 = ChatActivityEnterView.f8;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                chatActivityEnterView.O1 = floatValue;
                db2 G0 = chatActivityEnterView.G0();
                if (G0 != null) {
                    G0.setInputBubbleExtraAlpha(1.0f - floatValue);
                }
                sx1 sx1Var = chatActivityEnterView.f1;
                if (sx1Var != null) {
                    sx1Var.invalidate();
                    break;
                }
                break;
            case 2:
                int i3 = ChatActivityEnterView.f8;
                dy1 dy1Var = chatActivityEnterView.y2;
                if (dy1Var != null) {
                    dy1Var.setTranslationX(dy1Var.a);
                    break;
                }
                break;
            case 3:
                int i4 = ChatActivityEnterView.f8;
                chatActivityEnterView.b2.invalidate();
                break;
            case 4:
                int i5 = ChatActivityEnterView.f8;
                chatActivityEnterView.b2.invalidate();
                break;
            case 5:
                int i6 = ChatActivityEnterView.f8;
                chatActivityEnterView.x0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mz1 mz1Var = chatActivityEnterView.V0;
                if (mz1Var != null) {
                    mz1Var.Z();
                    break;
                }
                break;
            case 6:
                int i7 = ChatActivityEnterView.f8;
                chatActivityEnterView.y2.setTranslationX(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 7:
                int i8 = ChatActivityEnterView.f8;
                dy1 dy1Var2 = chatActivityEnterView.y2;
                if (dy1Var2 != null) {
                    dy1Var2.setTranslationX(dy1Var2.a);
                    break;
                }
                break;
            case 8:
                int i9 = ChatActivityEnterView.f8;
                chatActivityEnterView.U6 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                l lVar = chatActivityEnterView.D2;
                if (lVar != null) {
                    lVar.invalidate();
                }
                ChatActivityEnterView.RecordCircle recordCircle = chatActivityEnterView.C2;
                if (recordCircle != null) {
                    recordCircle.invalidate();
                    break;
                }
                break;
            case 9:
                int i10 = ChatActivityEnterView.f8;
                chatActivityEnterView.C2.setTransformToSeekbar(((Float) valueAnimator.getAnimatedValue()).floatValue());
                if (!chatActivityEnterView.d1) {
                    chatActivityEnterView.i1.setAlpha(chatActivityEnterView.J1 ? 1.0f : chatActivityEnterView.C2.getTransformToSeekbarProgressStep3());
                    chatActivityEnterView.i1.invalidate();
                }
                chatActivityEnterView.Z0();
                break;
            case 10:
                int i11 = ChatActivityEnterView.f8;
                chatActivityEnterView.getClass();
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                chatActivityEnterView.l2.setScaleX(hm.R1(0.6f, 1.0f, floatValue2));
                chatActivityEnterView.l2.setScaleY(hm.R1(0.6f, 1.0f, floatValue2));
                chatActivityEnterView.l2.setAlpha(floatValue2);
                break;
            case 11:
                int i12 = ChatActivityEnterView.f8;
                chatActivityEnterView.u(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            default:
                int i13 = ChatActivityEnterView.f8;
                chatActivityEnterView.K7 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                chatActivityEnterView.w2();
                break;
        }
    }
}
