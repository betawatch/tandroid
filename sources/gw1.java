// default package

import android.animation.ValueAnimator;
import android.view.animation.AnimationUtils;
import org.telegram.messenger.Utilities;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gw1 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ float b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ gw1(at5 at5Var, ll8 ll8Var, h11 h11Var, float f) {
        this.c = at5Var;
        this.d = ll8Var;
        this.e = h11Var;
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
                oz1 oz1Var = (oz1) obj2;
                ChatActivityEnterView.RecordCircle recordCircle = (ChatActivityEnterView.RecordCircle) obj;
                int i = ChatActivityEnterView.X7;
                float f2 = chatActivityEnterView.M5;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (f2 != 0.0f) {
                    floatValue = Math.max(floatValue, ((chatActivityEnterView.M5 != 0.0f ? AnimationUtils.currentAnimationTimeMillis() - chatActivityEnterView.N5 : chatActivityEnterView.T5) / 1000.0f) * 1000.0f);
                }
                chatActivityEnterView.T5 = floatValue;
                float interpolation = q53.g.getInterpolation(Utilities.i((floatValue - 60.0f) / 170.0f, 1.0f, 0.0f));
                float f3 = chatActivityEnterView.U5;
                float i2 = Utilities.i((floatValue - f3) / Math.max(60.0f, chatActivityEnterView.V5 - f3), 1.0f, 0.0f);
                oz1Var.w = interpolation;
                oz1Var.x = i2;
                oz1Var.invalidate();
                double radians = Math.toRadians(oz1Var.e());
                chatActivityEnterView.L5.S = ((float) Math.sin(radians)) * f;
                chatActivityEnterView.L5.T = (1.0f - ((float) Math.cos(radians))) * f;
                float f4 = chatActivityEnterView.W5;
                if (floatValue >= f4) {
                    float min = Math.min(1.0f, (floatValue - f4) / 260.0f);
                    oz1Var.y = min;
                    oz1Var.invalidate();
                    chatActivityEnterView.s(min);
                }
                recordCircle.invalidate();
                break;
            default:
                h11 h11Var = (h11) obj;
                jf9 jf9Var = ((at5) obj3).a;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                t58 t58Var = new t58(new ll8[]{(ll8) obj2});
                h11Var.getClass();
                t58Var.c = h11Var instanceof d11 ? -1 : jf9Var.getCurrentColor();
                t58Var.d = floatValue2 * f;
                t58Var.e = h11Var;
                w18 painting = jf9Var.getPainting();
                if (painting.L == null) {
                    boolean z = true;
                    painting.f.f(new p17(painting, t58Var, z, z, null, (byte) 1));
                    break;
                }
                break;
        }
    }

    public /* synthetic */ gw1(ChatActivityEnterView chatActivityEnterView, oz1 oz1Var, float f, ChatActivityEnterView.RecordCircle recordCircle) {
        this.c = chatActivityEnterView;
        this.d = oz1Var;
        this.b = f;
        this.e = recordCircle;
    }
}
