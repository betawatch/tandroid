// default package

import android.animation.ValueAnimator;
import android.view.animation.AnimationUtils;
import org.telegram.messenger.Utilities;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class uw1 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ float b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ uw1(wt5 wt5Var, bm8 bm8Var, u11 u11Var, float f) {
        this.c = wt5Var;
        this.d = bm8Var;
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
                c02 c02Var = (c02) obj2;
                ChatActivityEnterView.RecordCircle recordCircle = (ChatActivityEnterView.RecordCircle) obj;
                int i = ChatActivityEnterView.Y7;
                float f2 = chatActivityEnterView.M5;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (f2 != 0.0f) {
                    floatValue = Math.max(floatValue, ((chatActivityEnterView.M5 != 0.0f ? AnimationUtils.currentAnimationTimeMillis() - chatActivityEnterView.N5 : chatActivityEnterView.T5) / 1000.0f) * 1000.0f);
                }
                chatActivityEnterView.T5 = floatValue;
                float interpolation = k63.g.getInterpolation(Utilities.i((floatValue - 60.0f) / 170.0f, 1.0f, 0.0f));
                float f3 = chatActivityEnterView.U5;
                float i2 = Utilities.i((floatValue - f3) / Math.max(60.0f, chatActivityEnterView.V5 - f3), 1.0f, 0.0f);
                c02Var.w = interpolation;
                c02Var.x = i2;
                c02Var.invalidate();
                double radians = Math.toRadians(c02Var.e());
                chatActivityEnterView.L5.S = ((float) Math.sin(radians)) * f;
                chatActivityEnterView.L5.T = (1.0f - ((float) Math.cos(radians))) * f;
                float f4 = chatActivityEnterView.W5;
                if (floatValue >= f4) {
                    float min = Math.min(1.0f, (floatValue - f4) / 260.0f);
                    c02Var.y = min;
                    c02Var.invalidate();
                    chatActivityEnterView.s(min);
                    if (!chatActivityEnterView.Y5) {
                        chatActivityEnterView.Y5 = true;
                        chatActivityEnterView.G2(true);
                    }
                }
                recordCircle.invalidate();
                break;
            default:
                u11 u11Var = (u11) obj;
                zf9 zf9Var = ((wt5) obj3).a;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                j68 j68Var = new j68(new bm8[]{(bm8) obj2});
                u11Var.getClass();
                j68Var.c = u11Var instanceof q11 ? -1 : zf9Var.getCurrentColor();
                j68Var.d = floatValue2 * f;
                j68Var.e = u11Var;
                m28 painting = zf9Var.getPainting();
                if (painting.L == null) {
                    boolean z = true;
                    painting.f.f(new k27(painting, j68Var, z, z, null, (byte) 1));
                    break;
                }
                break;
        }
    }

    public /* synthetic */ uw1(ChatActivityEnterView chatActivityEnterView, c02 c02Var, float f, ChatActivityEnterView.RecordCircle recordCircle) {
        this.c = chatActivityEnterView;
        this.d = c02Var;
        this.b = f;
        this.e = recordCircle;
    }
}
