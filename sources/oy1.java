// default package

import android.animation.ValueAnimator;
import android.view.animation.AnimationUtils;
import org.telegram.messenger.Utilities;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class oy1 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ float b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ oy1(h26 h26Var, rx8 rx8Var, p31 p31Var, float f) {
        this.c = h26Var;
        this.d = rx8Var;
        this.e = p31Var;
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
                y12 y12Var = (y12) obj2;
                ChatActivityEnterView.RecordCircle recordCircle = (ChatActivityEnterView.RecordCircle) obj;
                float f2 = ChatActivityEnterView.s9;
                float f3 = chatActivityEnterView.P5;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (f3 != 0.0f) {
                    floatValue = Math.max(floatValue, ((chatActivityEnterView.P5 != 0.0f ? AnimationUtils.currentAnimationTimeMillis() - chatActivityEnterView.Q5 : chatActivityEnterView.W5) / 1000.0f) * 1000.0f);
                }
                chatActivityEnterView.W5 = floatValue;
                float interpolation = d93.g.getInterpolation(Utilities.i((floatValue - 60.0f) / 170.0f, 1.0f, 0.0f));
                float f4 = chatActivityEnterView.X5;
                float i = Utilities.i((floatValue - f4) / Math.max(60.0f, chatActivityEnterView.Y5 - f4), 1.0f, 0.0f);
                y12Var.w = interpolation;
                y12Var.x = i;
                y12Var.invalidate();
                double radians = Math.toRadians(y12Var.g());
                chatActivityEnterView.O5.S = ((float) Math.sin(radians)) * f;
                chatActivityEnterView.O5.T = (1.0f - ((float) Math.cos(radians))) * f;
                float f5 = chatActivityEnterView.Z5;
                if (floatValue >= f5) {
                    float min = Math.min(1.0f, (floatValue - f5) / 260.0f);
                    y12Var.y = min;
                    y12Var.invalidate();
                    chatActivityEnterView.u(min);
                    if (!chatActivityEnterView.b6) {
                        chatActivityEnterView.b6 = true;
                        chatActivityEnterView.O2(true);
                    }
                }
                recordCircle.invalidate();
                break;
            default:
                p31 p31Var = (p31) obj;
                zr9 zr9Var = ((h26) obj3).a;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ai8 ai8Var = new ai8(new rx8[]{(rx8) obj2});
                p31Var.getClass();
                ai8Var.c = p31Var instanceof l31 ? -1 : zr9Var.getCurrentColor();
                ai8Var.d = floatValue2 * f;
                ai8Var.e = p31Var;
                ce8 painting = zr9Var.getPainting();
                if (painting.L == null) {
                    boolean z = true;
                    painting.f.f(new ob7(painting, ai8Var, z, z, null, (byte) 1));
                    break;
                }
                break;
        }
    }

    public /* synthetic */ oy1(ChatActivityEnterView chatActivityEnterView, y12 y12Var, float f, ChatActivityEnterView.RecordCircle recordCircle) {
        this.c = chatActivityEnterView;
        this.d = y12Var;
        this.b = f;
        this.e = recordCircle;
    }
}
