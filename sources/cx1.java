// default package

import android.animation.ValueAnimator;
import android.view.animation.AnimationUtils;
import org.telegram.messenger.Utilities;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cx1 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ float b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ cx1(ov5 ov5Var, wo8 wo8Var, e21 e21Var, float f) {
        this.c = ov5Var;
        this.d = wo8Var;
        this.e = e21Var;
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
                k02 k02Var = (k02) obj2;
                ChatActivityEnterView.RecordCircle recordCircle = (ChatActivityEnterView.RecordCircle) obj;
                int i = ChatActivityEnterView.W7;
                float f2 = chatActivityEnterView.M5;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (f2 != 0.0f) {
                    floatValue = Math.max(floatValue, ((chatActivityEnterView.M5 != 0.0f ? AnimationUtils.currentAnimationTimeMillis() - chatActivityEnterView.N5 : chatActivityEnterView.T5) / 1000.0f) * 1000.0f);
                }
                chatActivityEnterView.T5 = floatValue;
                float interpolation = t63.g.getInterpolation(Utilities.i((floatValue - 60.0f) / 170.0f, 1.0f, 0.0f));
                float f3 = chatActivityEnterView.U5;
                float i2 = Utilities.i((floatValue - f3) / Math.max(60.0f, chatActivityEnterView.V5 - f3), 1.0f, 0.0f);
                k02Var.w = interpolation;
                k02Var.x = i2;
                k02Var.invalidate();
                double radians = Math.toRadians(k02Var.e());
                chatActivityEnterView.L5.S = ((float) Math.sin(radians)) * f;
                chatActivityEnterView.L5.T = (1.0f - ((float) Math.cos(radians))) * f;
                float f4 = chatActivityEnterView.W5;
                if (floatValue >= f4) {
                    float min = Math.min(1.0f, (floatValue - f4) / 260.0f);
                    k02Var.y = min;
                    k02Var.invalidate();
                    chatActivityEnterView.s(min);
                    if (!chatActivityEnterView.Y5) {
                        chatActivityEnterView.Y5 = true;
                        chatActivityEnterView.F2(true);
                    }
                }
                recordCircle.invalidate();
                break;
            default:
                e21 e21Var = (e21) obj;
                si9 si9Var = ((ov5) obj3).a;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                e98 e98Var = new e98(new wo8[]{(wo8) obj2});
                e21Var.getClass();
                e98Var.c = e21Var instanceof a21 ? -1 : si9Var.getCurrentColor();
                e98Var.d = floatValue2 * f;
                e98Var.e = e21Var;
                i58 painting = si9Var.getPainting();
                if (painting.L == null) {
                    boolean z = true;
                    painting.f.f(new e47(painting, e98Var, z, z, null, (byte) 1));
                    break;
                }
                break;
        }
    }

    public /* synthetic */ cx1(ChatActivityEnterView chatActivityEnterView, k02 k02Var, float f, ChatActivityEnterView.RecordCircle recordCircle) {
        this.c = chatActivityEnterView;
        this.d = k02Var;
        this.b = f;
        this.e = recordCircle;
    }
}
