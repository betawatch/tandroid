// default package

import android.animation.ValueAnimator;
import android.view.animation.AnimationUtils;
import org.telegram.messenger.Utilities;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class gv1 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ float b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ gv1(lr5 lr5Var, lj8 lj8Var, x11 x11Var, float f) {
        this.c = lr5Var;
        this.d = lj8Var;
        this.e = x11Var;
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
                ny1 ny1Var = (ny1) obj2;
                ChatActivityEnterView.RecordCircle recordCircle = (ChatActivityEnterView.RecordCircle) obj;
                float f2 = ChatActivityEnterView.s9;
                float f3 = chatActivityEnterView.P5;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (f3 != 0.0f) {
                    floatValue = Math.max(floatValue, ((chatActivityEnterView.P5 != 0.0f ? AnimationUtils.currentAnimationTimeMillis() - chatActivityEnterView.Q5 : chatActivityEnterView.W5) / 1000.0f) * 1000.0f);
                }
                chatActivityEnterView.W5 = floatValue;
                float interpolation = q33.g.getInterpolation(Utilities.i((floatValue - 60.0f) / 170.0f, 1.0f, 0.0f));
                float f4 = chatActivityEnterView.X5;
                float i = Utilities.i((floatValue - f4) / Math.max(60.0f, chatActivityEnterView.Y5 - f4), 1.0f, 0.0f);
                ny1Var.w = interpolation;
                ny1Var.x = i;
                ny1Var.invalidate();
                double radians = Math.toRadians(ny1Var.g());
                chatActivityEnterView.O5.S = ((float) Math.sin(radians)) * f;
                chatActivityEnterView.O5.T = (1.0f - ((float) Math.cos(radians))) * f;
                float f5 = chatActivityEnterView.Z5;
                if (floatValue >= f5) {
                    float min = Math.min(1.0f, (floatValue - f5) / 260.0f);
                    ny1Var.y = min;
                    ny1Var.invalidate();
                    chatActivityEnterView.u(min);
                    if (!chatActivityEnterView.b6) {
                        chatActivityEnterView.b6 = true;
                        chatActivityEnterView.Q2(true);
                    }
                }
                recordCircle.invalidate();
                break;
            default:
                x11 x11Var = (x11) obj;
                jb9 jb9Var = ((lr5) obj3).a;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                p48 p48Var = new p48(new lj8[]{(lj8) obj2});
                x11Var.getClass();
                p48Var.c = x11Var instanceof t11 ? -1 : jb9Var.getCurrentColor();
                p48Var.d = floatValue2 * f;
                p48Var.e = x11Var;
                a18 painting = jb9Var.getPainting();
                if (painting.L == null) {
                    boolean z = true;
                    painting.f.f(new vz6(painting, p48Var, z, z, null, (byte) 1));
                    break;
                }
                break;
        }
    }

    public /* synthetic */ gv1(ChatActivityEnterView chatActivityEnterView, ny1 ny1Var, float f, ChatActivityEnterView.RecordCircle recordCircle) {
        this.c = chatActivityEnterView;
        this.d = ny1Var;
        this.b = f;
        this.e = recordCircle;
    }
}
