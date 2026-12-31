// default package

import android.animation.ValueAnimator;
import android.view.animation.AnimationUtils;
import org.telegram.messenger.Utilities;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class sv1 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ float b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ sv1(jt5 jt5Var, fm8 fm8Var, c21 c21Var, float f) {
        this.c = jt5Var;
        this.d = fm8Var;
        this.e = c21Var;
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
                az1 az1Var = (az1) obj2;
                ChatActivityEnterView.RecordCircle recordCircle = (ChatActivityEnterView.RecordCircle) obj;
                float f2 = ChatActivityEnterView.s9;
                float f3 = chatActivityEnterView.P5;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (f3 != 0.0f) {
                    floatValue = Math.max(floatValue, ((chatActivityEnterView.P5 != 0.0f ? AnimationUtils.currentAnimationTimeMillis() - chatActivityEnterView.Q5 : chatActivityEnterView.W5) / 1000.0f) * 1000.0f);
                }
                chatActivityEnterView.W5 = floatValue;
                float interpolation = t43.g.getInterpolation(Utilities.i((floatValue - 60.0f) / 170.0f, 1.0f, 0.0f));
                float f4 = chatActivityEnterView.X5;
                float i = Utilities.i((floatValue - f4) / Math.max(60.0f, chatActivityEnterView.Y5 - f4), 1.0f, 0.0f);
                az1Var.w = interpolation;
                az1Var.x = i;
                az1Var.invalidate();
                double radians = Math.toRadians(az1Var.g());
                chatActivityEnterView.O5.S = ((float) Math.sin(radians)) * f;
                chatActivityEnterView.O5.T = (1.0f - ((float) Math.cos(radians))) * f;
                float f5 = chatActivityEnterView.Z5;
                if (floatValue >= f5) {
                    float min = Math.min(1.0f, (floatValue - f5) / 260.0f);
                    az1Var.y = min;
                    az1Var.invalidate();
                    chatActivityEnterView.u(min);
                    if (!chatActivityEnterView.b6) {
                        chatActivityEnterView.b6 = true;
                        chatActivityEnterView.Q2(true);
                    }
                }
                recordCircle.invalidate();
                break;
            default:
                c21 c21Var = (c21) obj;
                cf9 cf9Var = ((jt5) obj3).a;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                e78 e78Var = new e78(new fm8[]{(fm8) obj2});
                c21Var.getClass();
                e78Var.c = c21Var instanceof y11 ? -1 : cf9Var.getCurrentColor();
                e78Var.d = floatValue2 * f;
                e78Var.e = c21Var;
                q38 painting = cf9Var.getPainting();
                if (painting.L == null) {
                    boolean z = true;
                    painting.f.f(new d27(painting, e78Var, z, z, null, (byte) 1));
                    break;
                }
                break;
        }
    }

    public /* synthetic */ sv1(ChatActivityEnterView chatActivityEnterView, az1 az1Var, float f, ChatActivityEnterView.RecordCircle recordCircle) {
        this.c = chatActivityEnterView;
        this.d = az1Var;
        this.b = f;
        this.e = recordCircle;
    }
}
