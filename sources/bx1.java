// default package

import android.animation.ValueAnimator;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.l;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bx1 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ChatActivityEnterView b;

    public /* synthetic */ bx1(ChatActivityEnterView chatActivityEnterView, byte b) {
        this.a = b;
        this.b = chatActivityEnterView;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ChatActivityEnterView chatActivityEnterView = this.b;
        switch (b) {
            case 0:
                int i = ChatActivityEnterView.W7;
                chatActivityEnterView.G5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                chatActivityEnterView.p();
                break;
            case 1:
                int i2 = ChatActivityEnterView.W7;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                chatActivityEnterView.O1 = floatValue;
                yb2 F0 = chatActivityEnterView.F0();
                if (F0 != null) {
                    F0.setInputBubbleExtraAlpha(1.0f - floatValue);
                }
                dy1 dy1Var = chatActivityEnterView.f1;
                if (dy1Var != null) {
                    dy1Var.invalidate();
                    break;
                }
                break;
            case 2:
                int i3 = ChatActivityEnterView.W7;
                oy1 oy1Var = chatActivityEnterView.y2;
                if (oy1Var != null) {
                    oy1Var.setTranslationX(oy1Var.a);
                    break;
                }
                break;
            case 3:
                int i4 = ChatActivityEnterView.W7;
                chatActivityEnterView.b2.invalidate();
                break;
            case 4:
                int i5 = ChatActivityEnterView.W7;
                chatActivityEnterView.b2.invalidate();
                break;
            case 5:
                int i6 = ChatActivityEnterView.W7;
                chatActivityEnterView.x0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xz1 xz1Var = chatActivityEnterView.V0;
                if (xz1Var != null) {
                    xz1Var.Z();
                    break;
                }
                break;
            case 6:
                int i7 = ChatActivityEnterView.W7;
                chatActivityEnterView.y2.setTranslationX(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 7:
                int i8 = ChatActivityEnterView.W7;
                oy1 oy1Var2 = chatActivityEnterView.y2;
                if (oy1Var2 != null) {
                    oy1Var2.setTranslationX(oy1Var2.a);
                    break;
                }
                break;
            case 8:
                int i9 = ChatActivityEnterView.W7;
                chatActivityEnterView.T6 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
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
                int i10 = ChatActivityEnterView.W7;
                chatActivityEnterView.C2.setTransformToSeekbar(((Float) valueAnimator.getAnimatedValue()).floatValue());
                if (!chatActivityEnterView.d1) {
                    chatActivityEnterView.i1.setAlpha(chatActivityEnterView.J1 ? 1.0f : chatActivityEnterView.C2.getTransformToSeekbarProgressStep3());
                    chatActivityEnterView.i1.invalidate();
                }
                chatActivityEnterView.X0();
                break;
            case 10:
                int i11 = ChatActivityEnterView.W7;
                chatActivityEnterView.getClass();
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                chatActivityEnterView.l2.setScaleX(bm.U1(0.6f, 1.0f, floatValue2));
                chatActivityEnterView.l2.setScaleY(bm.U1(0.6f, 1.0f, floatValue2));
                chatActivityEnterView.l2.setAlpha(floatValue2);
                break;
            case 11:
                int i12 = ChatActivityEnterView.W7;
                chatActivityEnterView.v(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            default:
                int i13 = ChatActivityEnterView.W7;
                chatActivityEnterView.B7 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                chatActivityEnterView.q2();
                break;
        }
    }
}
