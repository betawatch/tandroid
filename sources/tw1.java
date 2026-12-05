// default package

import android.animation.ValueAnimator;
import android.view.animation.AnimationUtils;
import org.telegram.messenger.Utilities;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tw1 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ float b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ tw1(du5 du5Var, in8 in8Var, u11 u11Var, float f) {
        this.c = du5Var;
        this.d = in8Var;
        this.e = u11Var;
        this.b = f;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        float f = this.b;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.c;
        switch (b) {
            case 0:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj3;
                b02 b02Var = (b02) obj2;
                ChatActivityEnterView.RecordCircle recordCircle = (ChatActivityEnterView.RecordCircle) obj;
                int i = ChatActivityEnterView.Y7;
                float f2 = chatActivityEnterView.M5;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (f2 != 0.0f) {
                    floatValue = Math.max(floatValue, ((chatActivityEnterView.M5 != 0.0f ? AnimationUtils.currentAnimationTimeMillis() - chatActivityEnterView.N5 : chatActivityEnterView.T5) / 1000.0f) * 1000.0f);
                }
                chatActivityEnterView.T5 = floatValue;
                float interpolation = j63.g.getInterpolation(Utilities.i((floatValue - 60.0f) / 170.0f, 1.0f, 0.0f));
                float f3 = chatActivityEnterView.U5;
                float i2 = Utilities.i((floatValue - f3) / Math.max(60.0f, chatActivityEnterView.V5 - f3), 1.0f, 0.0f);
                b02Var.w = interpolation;
                b02Var.x = i2;
                b02Var.invalidate();
                double radians = Math.toRadians(b02Var.e());
                chatActivityEnterView.L5.S = ((float) Math.sin(radians)) * f;
                chatActivityEnterView.L5.T = (1.0f - ((float) Math.cos(radians))) * f;
                float f4 = chatActivityEnterView.W5;
                if (floatValue >= f4) {
                    float min = Math.min(1.0f, (floatValue - f4) / 260.0f);
                    b02Var.y = min;
                    b02Var.invalidate();
                    chatActivityEnterView.s(min);
                    if (!chatActivityEnterView.Y5) {
                        chatActivityEnterView.Y5 = true;
                        chatActivityEnterView.F2(true);
                    }
                }
                recordCircle.invalidate();
                break;
            default:
                u11 u11Var = (u11) obj;
                eh9 eh9Var = ((du5) obj3).a;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                s78 s78Var = new s78(new in8[]{(in8) obj2});
                u11Var.getClass();
                s78Var.c = u11Var instanceof q11 ? -1 : eh9Var.getCurrentColor();
                s78Var.d = floatValue2 * f;
                s78Var.e = u11Var;
                u38 painting = eh9Var.getPainting();
                if (painting.L == null) {
                    boolean z = true;
                    painting.f.f(new u27(painting, s78Var, z, z, null, (byte) 1));
                    break;
                }
                break;
        }
    }

    public /* synthetic */ tw1(ChatActivityEnterView chatActivityEnterView, b02 b02Var, float f, ChatActivityEnterView.RecordCircle recordCircle) {
        this.c = chatActivityEnterView;
        this.d = b02Var;
        this.b = f;
        this.e = recordCircle;
    }
}
