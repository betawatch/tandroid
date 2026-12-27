// default package

import android.animation.ValueAnimator;
import android.view.animation.AnimationUtils;
import org.telegram.messenger.Utilities;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ny1 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ float b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ ny1(f26 f26Var, rw8 rw8Var, o31 o31Var, float f) {
        this.c = f26Var;
        this.d = rw8Var;
        this.e = o31Var;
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
                x12 x12Var = (x12) obj2;
                ChatActivityEnterView.RecordCircle recordCircle = (ChatActivityEnterView.RecordCircle) obj;
                float f2 = ChatActivityEnterView.s9;
                float f3 = chatActivityEnterView.P5;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (f3 != 0.0f) {
                    floatValue = Math.max(floatValue, ((chatActivityEnterView.P5 != 0.0f ? AnimationUtils.currentAnimationTimeMillis() - chatActivityEnterView.Q5 : chatActivityEnterView.W5) / 1000.0f) * 1000.0f);
                }
                chatActivityEnterView.W5 = floatValue;
                float interpolation = c93.g.getInterpolation(Utilities.i((floatValue - 60.0f) / 170.0f, 1.0f, 0.0f));
                float f4 = chatActivityEnterView.X5;
                float i = Utilities.i((floatValue - f4) / Math.max(60.0f, chatActivityEnterView.Y5 - f4), 1.0f, 0.0f);
                x12Var.w = interpolation;
                x12Var.x = i;
                x12Var.invalidate();
                double radians = Math.toRadians(x12Var.g());
                chatActivityEnterView.O5.S = ((float) Math.sin(radians)) * f;
                chatActivityEnterView.O5.T = (1.0f - ((float) Math.cos(radians))) * f;
                float f5 = chatActivityEnterView.Z5;
                if (floatValue >= f5) {
                    float min = Math.min(1.0f, (floatValue - f5) / 260.0f);
                    x12Var.y = min;
                    x12Var.invalidate();
                    chatActivityEnterView.u(min);
                    if (!chatActivityEnterView.b6) {
                        chatActivityEnterView.b6 = true;
                        chatActivityEnterView.O2(true);
                    }
                }
                recordCircle.invalidate();
                break;
            default:
                o31 o31Var = (o31) obj;
                ar9 ar9Var = ((f26) obj3).a;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ah8 ah8Var = new ah8(new rw8[]{(rw8) obj2});
                o31Var.getClass();
                ah8Var.c = o31Var instanceof k31 ? -1 : ar9Var.getCurrentColor();
                ah8Var.d = floatValue2 * f;
                ah8Var.e = o31Var;
                cd8 painting = ar9Var.getPainting();
                if (painting.L == null) {
                    boolean z = true;
                    painting.f.f(new ab7(painting, ah8Var, z, z, null, (byte) 1));
                    break;
                }
                break;
        }
    }

    public /* synthetic */ ny1(ChatActivityEnterView chatActivityEnterView, x12 x12Var, float f, ChatActivityEnterView.RecordCircle recordCircle) {
        this.c = chatActivityEnterView;
        this.d = x12Var;
        this.b = f;
        this.e = recordCircle;
    }
}
